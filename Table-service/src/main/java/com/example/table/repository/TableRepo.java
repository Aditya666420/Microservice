package com.example.table.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.table.entity.RestaurantTable;



public interface TableRepo extends JpaRepository<RestaurantTable,Long> {

}

