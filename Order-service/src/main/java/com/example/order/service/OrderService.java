package com.example.order.service;



import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.order.dto.FoodReq;
import com.example.order.dto.FoodResp;
import com.example.order.dto.MenuItem;
import com.example.order.dto.RestaurantTable;
import com.example.order.entity.FoodOrder;
import com.example.order.repository.OrderRepo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;



@Service
public class OrderService {
	@Autowired
	OrderRepo orderRepo;
	@Autowired
	RemoteClientService rs;
	

	
	public String create(FoodReq req) {
		 List<FoodOrder>orderList=orderRepo.findAll();
		 int c = 0;
		if(orderList.size()!=0 ) {
			c = numberOfOrdersForTable(orderList,req.getTableID());
		}
		FoodOrder ord = new FoodOrder();
		RestaurantTable table = rs.getTableById(req.getTableID());
		if(table==null) {
			
			return "Enter valid table id";
		}
		ord.setTableId(req.getTableID());
		List<Long> itemsOrders = new ArrayList<>();
		for(Long id: req.getItemIds()) {
				MenuItem item = rs.getMenuById(id);
				if(item!= null) {
					itemsOrders.add(id);
				}
			
		}
		if(itemsOrders.size()+c>5) {
			return "Cannot Order more than 5 items";
		}
		ord.setItemsId(itemsOrders);
		ord.setOrderTime(LocalDateTime.now());
		ord.setStatus("PENDING");
		orderRepo.save(ord);
		return "Ordered saved SuccessFully";
		
	}
	public List<FoodResp> getAll() {
		List<FoodOrder> ordList = orderRepo.findAll();
		List<FoodResp> respL = new ArrayList<>();
		for(FoodOrder ord : ordList) {
			FoodResp resp = new FoodResp();
			List<MenuItem> arr = new ArrayList<>();
			for (long id : ord.getItemsId()) {
				MenuItem item = rs.getMenuById(id);
				arr.add(item);
			}
			resp.setItems(arr);
			resp.setOrderTime(ord.getOrderTime());
			RestaurantTable table = rs.getTableById(ord.getTableId());
			resp.setTable(table);
			resp.setAmount(getAmountById(ord.getId()));
			resp.setStatus(ord.getStatus());
			respL.add(resp);
			
		}
		return respL;
			
	}
	public FoodResp getOrderById(Long id) {
		FoodOrder order = orderRepo.findById(id).orElse(null);
		FoodResp resp = new FoodResp();
		RestaurantTable table = rs.getTableById(order.getTableId());
		resp.setTable(table);
		List<MenuItem> items = new ArrayList<>();
		for(Long itemId: order.getItemsId()) {
			MenuItem item = rs.getMenuById(itemId);
			items.add(item);
			
		}
		resp.setItems(items);
		resp.setAmount(getAmountById(order.getId()));
		resp.setOrderTime(order.getOrderTime());
		resp.setStatus(order.getStatus());
		return resp;
	}
	public double getAmountById(Long id) {
		FoodOrder order = orderRepo.findById(id).orElseThrow();
		double sum =0.0;
		for(Long itemId:order.getItemsId()) {
			MenuItem item = rs.getMenuById(itemId);
			sum += item.getPrice();
		}
		return sum;
	}
	public String getAmountByTablenumber(Long id) {
		List<FoodOrder> orders = orderRepo.findAll();
		double sum =0.0;
		for(FoodOrder ord : orders) {
			if(ord.getTableId()==id) {
				for(Long itemId:ord.getItemsId()) {
					MenuItem item = rs.getMenuById(itemId);
					sum += item.getPrice();
				}
			}
		}
		if (sum==0.0) {
			return "No order for table";
		}
		return "Price for table id "+id+" is "+sum;
	}
	public int numberOfOrdersForTable(List<FoodOrder> o,Long id) {
		int count =0;
		for(FoodOrder item: o) {
			if(id==item.getTableId()) {
				count += item.getItemsId().size();
			}
		}
		return count;
	}
	

}

