package com.example.demo.pre;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.entity.MenuItem;
import com.example.demo.repo.MenuRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadMenu(MenuRepository repo) {

        return args -> {

            if (repo.count() == 0) {

                MenuItem item1 = new MenuItem();
                item1.setName("Burger");
                item1.setPrice(120);

                MenuItem item2 = new MenuItem();
                item2.setName("Pizza");
                item2.setPrice(250);

                MenuItem item3 = new MenuItem();
                item3.setName("Pasta");
                item3.setPrice(180);

                repo.save(item1);
                repo.save(item2);
                repo.save(item3);
            }
        };
    }
}

