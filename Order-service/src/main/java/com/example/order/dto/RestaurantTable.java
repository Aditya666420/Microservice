package com.example.order.dto;





public class RestaurantTable {
	private Long id;
	private int tableNumber;
	private int cap;
	
	public RestaurantTable() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestaurantTable(Long id, int tableNumber, int cap) {
		super();
		this.id = id;
		this.tableNumber = tableNumber;
		this.cap = cap;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public int getTableNumber() {
		return tableNumber;
	}
	public void setTableNumber(int tableNumber) {
		this.tableNumber = tableNumber;
	}
	public int getCap() {
		return cap;
	}
	public void setCap(int cap) {
		this.cap = cap;
	}
	
	
}

