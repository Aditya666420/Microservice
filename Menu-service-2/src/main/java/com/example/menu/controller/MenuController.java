package com.example.menu.controller;



import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.menu.dto.MenuItemDTO;
import com.example.menu.entity.MenuItem;
import com.example.menu.service.MenuService;



@RestController
@RequestMapping("/menu2")
public class MenuController {
	
	@Autowired
	private MenuService service;
	
	
	@PostMapping
	public MenuItem createItem(@RequestBody MenuItemDTO dto) {
		
		return service.createItem(dto);
	}
	@GetMapping("/all")
	public List<MenuItemDTO> getAll(){
		return service.getAll();
	}
	@GetMapping("/{id}")
	public MenuItemDTO getById(@PathVariable Long id) {
		return service.getMenuById(id);
	}

}
