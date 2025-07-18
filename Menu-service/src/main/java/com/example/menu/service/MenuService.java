package com.example.menu.service;



import java.util.ArrayList;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.example.menu.dto.MenuItemDTO;
import com.example.menu.entity.MenuItem;
import com.example.menu.repo.MenuRepo;
import com.fasterxml.jackson.databind.ObjectMapper;

// import org.apache.el.stream.Optional; // Removed incorrect import
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;


@Service
public class MenuService {
	
	@Autowired
	private MenuRepo repo;
	private final KafkaTemplate<String, MenuItem> kafkaTemplate;
	private static final String TOPIC = "menu-topic";
	@Autowired
	private ObjectMapper objectMapper;
	public MenuService(KafkaTemplate<String, MenuItem> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	private static final Logger logger = LoggerFactory.getLogger(MenuService.class);
	// @KafkaListener annotation to listen for messages on the "menu-topic"
    @KafkaListener(topics = "menu-topic", groupId = "menu-group-2")
	public void consume(MenuItem menuItem) {
		
		 try {
            System.out.println("Received message: " + menuItem);
            // MenuItem menuItem = objectMapper.readValue(message, MenuItem.class);
			// Check if item already exists by ID
			Optional<MenuItem> existingItem = repo.findById(menuItem.getId());

			if (existingItem.isPresent()) {
				System.out.println("⚠️ Menu item with ID " + menuItem.getId() + " already exists. Skipping save.");
			} else {
				logger.info("Received menu item: {}", menuItem.getName());
				// Save the new menu item to the database
				repo.saveAndFlush(menuItem);
				System.out.println("✅ Saved new menu item to DB: " + menuItem);
			} 
            System.out.println("Saved menu item to DB: " + menuItem);
        } catch (Exception e) {
            System.err.println("Error while processing message: " + e.getMessage());
        }
	}
	public MenuItem createItem(MenuItemDTO dto) {
		
		MenuItem item = new MenuItem();
		Long id = ThreadLocalRandom.current().nextLong(1, 10); // Generate a random ID
		item.setId(id);
		item.setName(dto.getName());
		item.setPrice(dto.getPrice());
		item= repo.saveAndFlush(item);
		kafkaTemplate.send(TOPIC, item);
		logger.info("Menu item created: {}", item);
		return item;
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

