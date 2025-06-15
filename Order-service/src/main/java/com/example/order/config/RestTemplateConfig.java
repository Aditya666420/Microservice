package com.example.order.config;

import java.io.IOException;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

@Component
@Configuration
public class RestTemplateConfig {
	@Bean
	public RestTemplate restTemplate() {
		 return new RestTemplateBuilder()
		            .errorHandler(new DefaultResponseErrorHandler() {
		                @Override
		                public void handleError(org.springframework.http.client.ClientHttpResponse response) throws IOException {
		                    // This will force RestTemplate to throw exception on error status codes
		                    super.handleError(response);
		                }
		            })
		            .build();
	}

}
