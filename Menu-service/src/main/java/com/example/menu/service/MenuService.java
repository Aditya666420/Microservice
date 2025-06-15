package com.example.menu.service;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.menu.dto.MenuItemDTO;
import com.example.menu.entity.MenuItem;
import com.example.menu.repo.MenuRepo;



@Service
public class MenuService {
	
	@Autowired
	private MenuRepo repo;
	
	
	public MenuItem createItem(MenuItemDTO dto) {
		
		MenuItem item = new MenuItem();
		item.setName(dto.getName());
		item.setPrice(dto.getPrice());
		return repo.save(item);
	}
	public List<MenuItemDTO> getAll() {
		
		List<MenuItem> items = repo.findAll();
		List<MenuItemDTO> dtoList = new ArrayList<>();
		for(MenuItem item : items) {
			MenuItemDTO dto = new MenuItemDTO(item.getName(),item.getPrice(),item.getId());
			dtoList.add(dto);
		}
		return dtoList;
		
	}
	public MenuItemDTO getMenuById(Long id) {
		MenuItem item = repo.findById(id).orElse(null);
		return new MenuItemDTO(item.getName(),item.getPrice(),item.getId());
	}

}

