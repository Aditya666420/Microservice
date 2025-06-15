package com.example.order.repository;



import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order.entity.FoodOrder;



public interface OrderRepo extends JpaRepository<FoodOrder,Long>{
		List<FoodOrder> findByStatusInAndOrderTimeBefore(List<String> statuses,LocalDateTime orderTime);
}

