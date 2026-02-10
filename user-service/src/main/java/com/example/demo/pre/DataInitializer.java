package com.example.demo.pre;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadUsers(UserRepository repo) {

        return args -> {

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // ADMIN USER
            if (repo.findByUsername("admin") == null) {

                UserEntity admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");

                repo.save(admin);
            }

            // NORMAL USER
            if (repo.findByUsername("john") == null) {

                UserEntity user = new UserEntity();
                user.setUsername("john");
                user.setPassword(encoder.encode("123"));
                user.setRole("USER");

                repo.save(user);
            }
        };
    }
}

