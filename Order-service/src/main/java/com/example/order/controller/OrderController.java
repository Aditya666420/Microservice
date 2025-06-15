package com.example.order.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order.dto.FoodReq;
import com.example.order.dto.FoodResp;
import com.example.order.service.OrderService;



@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	private OrderService service;
	
	@PostMapping
	public String create(@RequestBody FoodReq req) {
		return service.create(req);
	}
	@GetMapping("/all")
	public List<FoodResp> getAll(){
		return service.getAll();
	}
	@GetMapping("/{id}")
	public FoodResp getByID(@PathVariable Long id) {
		return service.getOrderById(id);
	}
	@GetMapping("/tables/{id}/bill")
	public String getAmt(@PathVariable Long id) {
		return service.getAmountByTablenumber(id);
	}
}

