package com.example.order.entity;



import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name = "FoodOrder")
public class FoodOrder {
		
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Long id;
		
		private Long tableId;
		
		private List<Long> itemsId;
		private LocalDateTime orderTime;
		private String status;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getTableId() {
			return tableId;
		}
		public void setTableId(Long tableId) {
			this.tableId = tableId;
		}
		public List<Long> getItemsId() {
			return itemsId;
		}
		public void setItemsId(List<Long> itemsId) {
			this.itemsId = itemsId;
		}
		public LocalDateTime getOrderTime() {
			return orderTime;
		}
		public void setOrderTime(LocalDateTime orderTime) {
			this.orderTime = orderTime;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public FoodOrder(Long id, Long tableId, List<Long> itemsId, LocalDateTime orderTime, String status) {
			super();
			this.id = id;
			this.tableId = tableId;
			this.itemsId = itemsId;
			this.orderTime = orderTime;
			this.status = status;
		}
		public FoodOrder() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		
		
}

