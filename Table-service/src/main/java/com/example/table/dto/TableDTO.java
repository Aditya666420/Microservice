package com.example.table.dto;



public class TableDTO {
	Long id;
	private int tableNumber;
	private int cap;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public TableDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public TableDTO(int tableNumber, int cap,Long id) {
		super();
		this.tableNumber = tableNumber;
		this.cap = cap;
		this.id=id;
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
