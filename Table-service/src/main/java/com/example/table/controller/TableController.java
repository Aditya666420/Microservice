package com.example.table.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.table.dto.TableDTO;
import com.example.table.entity.RestaurantTable;
import com.example.table.service.TableService;



@RestController
@RequestMapping("/table")
public class TableController {
	
	@Autowired
	private TableService service;
	
	
	@PostMapping
	public RestaurantTable createTable(@RequestBody TableDTO dto) {
		return service.createTable(dto);
	}
	@GetMapping("/all")
	public List<TableDTO> getAll(){
		return service.getAll();
	}
	@GetMapping("/{id}")
	public TableDTO getById(@PathVariable Long id) {
		return service.getTableById(id);
	}

}

