package com.example.demo.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AuthRequest;
import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepository;
import com.example.demo.security.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public String register(@RequestBody UserEntity user) {

        if (repo.findByUsername(user.getUsername()) != null) {
            return "User already exists";
        }

        user.setPassword(encoder.encode(user.getPassword()));

        repo.save(user);

        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest req) {

        try {
            authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(),
                        req.getPassword()
                )
            );
        } catch (Exception e) {
            return "Invalid Username or Password";
        }

        UserEntity dbUser = repo.findByUsername(req.getUsername());

        return jwtUtil.generateToken(
                dbUser.getUsername(),
                dbUser.getRole(),
                dbUser.getId()
                
        );
        
    }
    @GetMapping("/validate/{id}")
    public UserEntity getUser(@PathVariable Long id) {
    	UserEntity u = repo.findById(id).orElse(null);
    	if(u != null) {
    		return u;
    	}
    	return null;
    }
    @GetMapping("/name/{id}")
    public String getUsername(@PathVariable Long id) {
    	UserEntity u = repo.findById(id).orElse(null);
    	if(u != null) {
    		return u.getUsername();
    	}
    	return null;
    }
}
