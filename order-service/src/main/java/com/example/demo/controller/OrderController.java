package com.example.demo.controller;



import com.example.demo.dto.OrderRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.service.OrderService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * Place an order
     * Client sends list of menu item IDs: [1,2,3]
     * userId is extracted from API Gateway header
     */
    @PostMapping
    public ResponseEntity<OrderEntity> placeOrder(@RequestBody OrderRequest request,
    		HttpServletRequest userReq) {
    	String userId_st = userReq.getHeader("userId");
    	Long userId = Long.parseLong(userId_st);
    	String authHeader = userReq.getHeader("authHeader");
        OrderEntity order = orderService.placeOrder(userId, request.getItemIds(),authHeader);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    /**
     * Get all orders for the authenticated user
     */
    @GetMapping
    public ResponseEntity<List<OrderEntity>> getOrders(HttpServletRequest userReq) {
    	String userId_st = userReq.getHeader("userId");
    	Long userId = Long.parseLong(userId_st);
        List<OrderEntity> orders = orderService.getOrdersForUser(userId);
        return ResponseEntity.ok(orders);
    }
    
    @SuppressWarnings("rawtypes")
	@GetMapping("/admin/all")
    public ResponseEntity<?> getOrdersAll(HttpServletRequest userReq) {
    	
    	String role = userReq.getHeader("roles");
    	if (role == null || !role.equals("ADMIN")) {
            return new ResponseEntity<>("Only admin can access",HttpStatus.UNAUTHORIZED);
        }
    		
    	
    	
        List<OrderEntity> orders = orderService.getAll();
        return ResponseEntity.ok(orders);
    }

    /**
     * Calculate total bill for the authenticated user
     */
    @GetMapping("/bill")
    public ResponseEntity<String> getBill(HttpServletRequest userReq) {
    	String userId_st = userReq.getHeader("userId");
    	Long userId = Long.parseLong(userId_st);
    	String authHeader = userReq.getHeader("authHeader");
        String billSummary = orderService.calculateBill(userId,authHeader);
        return ResponseEntity.ok(billSummary);
    }
}

