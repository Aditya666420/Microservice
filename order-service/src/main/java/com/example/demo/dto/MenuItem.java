package com.example.demo.dto;

import jakarta.persistence.Embeddable;

@Embeddable
public class MenuItem {
    private Long id;      // menu item id from Menu Service
    private String name;  // optional
    private double price; // optional
	public MenuItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public MenuItem(Long id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
    
    
}


