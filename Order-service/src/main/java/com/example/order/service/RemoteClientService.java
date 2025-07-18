package com.example.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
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
       
        try{
             return restTemplate.getForObject("http://localhost:8080/menu/" + id, MenuItem.class);
        }catch(RestClientException ex){
            System.out.println("Error fetching menu item from menu-service 1: " + ex.getMessage());
            try {
                return restTemplate.getForObject("http://localhost:8080/menu2/" + id, MenuItem.class);
            } catch (RestClientException e) {
                System.out.println("Error fetching menu item from menu-service 2: " + e.getMessage());
                throw e; // rethrow to trigger fallback
            }
            
        }
    }

    public MenuItem menuFallBackById(Long id, Throwable e) {
        System.out.println("Fallback for menu item " + id + ": " + e.getMessage());
        return new MenuItem(0L, "Unavailable", 0.0);
    }

    @CircuitBreaker(name = "MenuServiceBreaker", fallbackMethod = "menuArrayFallBack")
    public MenuItem[] getMenuArray() {
        
        try{
            return restTemplate.getForObject("http://localhost:8080/menu/all", MenuItem[].class);
        }catch(RestClientException e) {
            System.out.println("Error fetching menu items from menu-service 1: " + e.getMessage());
            try {
                return restTemplate.getForObject("http://localhost:8080/menu2/all", MenuItem[].class);
            } catch (RestClientException ex) {
                System.out.println("Error fetching menu items from menu-service 2: " + ex.getMessage());
                throw ex; // rethrow to trigger fallback
            }
        }
    }

    public MenuItem[] menuArrayFallBack(Throwable t) {
        System.out.println("Fallback for menu array: " + t.getMessage());
        return new MenuItem[0];
    }
}

