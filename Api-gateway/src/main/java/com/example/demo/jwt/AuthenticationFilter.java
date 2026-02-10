package com.example.demo.jwt;








import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.UserDto;

import reactor.core.publisher.Mono;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    private final JwtUtil jwtUtil;

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Autowired
    public AuthenticationFilter(JwtUtil jwtUtil) {
        super(Config.class);
        this.jwtUtil = jwtUtil;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            String path = request.getURI().getPath();

            // Allow login/register without token
            if (path.contains("/auth/login") || path.contains("/auth/register")) {
                return chain.filter(exchange);
            }

            // Check Authorization header
            String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                        "Missing or invalid Authorization Header"));
            }

            String token = authHeader.substring(7);

            // Validate JWT
            if (!jwtUtil.isTokenValid(token)) {
                return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Token"));
            }

            // Extract claims
            String username = jwtUtil.extractUsername(token);
            String role = jwtUtil.extractRole(token);
            String userId = jwtUtil.extractUserId(token);

            WebClient webClient = webClientBuilder.build();

            // Call User Service reactively to fetch actual user
            return webClient.get()
                    .uri("http://USER-SERVICE/auth/validate/{id}", userId)
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .flatMap(user -> {
                        // Validate claims
                        if (!user.getUsername().equals(username) || !user.getRole().equalsIgnoreCase(role)) {
                            return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                                    "JWT claims do not match actual user"));
                        }

                        // Add headers for downstream services
                        ServerHttpRequest modifiedRequest = exchange.getRequest()
                                .mutate()
                                .header("username", username)
                                .header("role", role)
                                .header("userId", userId)
                                .header("authHeader",authHeader )
                                .build();

                        return chain.filter(exchange.mutate().request(modifiedRequest).build());
                    })
                    .onErrorResume(e ->{ 
                    e.printStackTrace();
                    return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                            e.getMessage()));
                    });
        };
    }

    public static class Config {
        // Optional custom config
    }
}

