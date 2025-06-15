package com.example.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.order.dto.MenuItem;
import com.example.order.dto.RestaurantTable;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class RemoteClientService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "TableServiceBreaker", fallbackMethod = "tableFallBack")
    public RestaurantTable getTableById(Long id) {
        return restTemplate.getForObject("http://localhost:8080/table/" + id, RestaurantTable.class);
    }

    public RestaurantTable tableFallBack(Long id, Throwable t) {
        System.out.println("Fallback triggered for table id " + id + ": " + t.getMessage());
        return new RestaurantTable(0L, 0, 0);
    }

    @CircuitBreaker(name = "MenuServiceBreaker", fallbackMethod = "menuFallBackById")
    public MenuItem getMenuById(Long id) {
        return restTemplate.getForObject("http://localhost:8080/menu/" + id, MenuItem.class);
    }

    public MenuItem menuFallBackById(Long id, Throwable e) {
        System.out.println("Fallback for menu item " + id + ": " + e.getMessage());
        return new MenuItem(0L, "Unavailable", 0.0);
    }

    @CircuitBreaker(name = "MenuServiceBreaker", fallbackMethod = "menuArrayFallBack")
    public MenuItem[] getMenuArray() {
        return restTemplate.getForObject("http://localhost:8080/menu/all", MenuItem[].class);
    }

    public MenuItem[] menuArrayFallBack(Throwable t) {
        System.out.println("Fallback for menu array: " + t.getMessage());
        return new MenuItem[0];
    }
}

