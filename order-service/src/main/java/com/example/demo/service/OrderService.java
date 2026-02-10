package com.example.demo.service;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.example.demo.dto.MenuItem;
import com.example.demo.entity.OrderEntity;
import com.example.demo.repo.OrderRepo;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

	@Autowired
    private  OrderRepo orderRepo;

	@Autowired
	private WebClient.Builder webClientBuilder;
    

    /**
     * Place an order for a user
     * @param userId the id of the user placing the order
     * @param menuItemIds list of menu item ids to order
     * @return saved Order object
     */
    public OrderEntity placeOrder(Long userId, List<Long> menuItemIds,String authHeader) {
        // Fetch menu items from Menu Service using WebClient
    	 WebClient webClient = webClientBuilder.build();
    	
        List<MenuItem> menuItems = menuItemIds.stream().map(id -> {
            try {
                return webClient.get()
                		.uri("http://MENU-SERVICE/menu/{id}", id)
                		.header(HttpHeaders.AUTHORIZATION, authHeader)
                        .retrieve()
                        .bodyToMono(MenuItem.class)
                        .block(); // block is okay here for simplicity
            } catch (WebClientResponseException.NotFound e) {
                throw new RuntimeException("Menu item with id " + id + " not found");
            }
        }).collect(Collectors.toList());

        OrderEntity order = new OrderEntity();
        order.setUserId(userId);
        order.setMenuItems(menuItems);

        return orderRepo.save(order);
    }

    /**
     * Get all orders for a user
     */
    public List<OrderEntity> getOrdersForUser(Long userId) {
        List<OrderEntity> o = orderRepo.findByUserId(userId);
        return o;
    }
    // only admin access
    public List<OrderEntity> getAll(){
    	return orderRepo.findAll();
    }

    /**
     * Calculate total bill for a user
     */
    public String calculateBill(Long userId,String authHeader) {
        List<OrderEntity> orders = orderRepo.findByUserId(userId);
        double bill = orders.stream()
                .flatMap(order -> order.getMenuItems().stream())
                .mapToDouble(MenuItem::getPrice)
                .sum();
        // use web clinet to fetch the usern by id
        String username="";
        WebClient webClientUser = webClientBuilder.baseUrl("http://USER-SERVICE/auth/name").build();
        try {
            username = webClientUser.get()
                    .uri("/{id}", userId)
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (WebClientResponseException.NotFound e) {
            username = "Unknown User";
        }
        
        return "Bill for "+username+" is = "+ bill; 
        
    }
}

