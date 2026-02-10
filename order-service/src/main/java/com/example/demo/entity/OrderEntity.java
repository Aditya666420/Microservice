package com.example.demo.entity;

import java.util.List;

import com.example.demo.dto.MenuItem;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Save user id
    private Long userId; // user who placed the order

    @ElementCollection
    @CollectionTable(
        name = "order_menu_items",
        joinColumns = @JoinColumn(name = "order_id")
    )
    private List<MenuItem> menuItems; // list of MenuItems

	public OrderEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OrderEntity(Long id, Long userId, List<MenuItem> menuItems) {
		super();
		this.id = id;
		this.userId = userId;
		this.menuItems = menuItems;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public List<MenuItem> getMenuItems() {
		return menuItems;
	}

	public void setMenuItems(List<MenuItem> menuItems) {
		this.menuItems = menuItems;
	}
    
    
}

