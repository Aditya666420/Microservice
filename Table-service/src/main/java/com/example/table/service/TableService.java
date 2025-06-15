package com.example.table.service;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.table.dto.TableDTO;
import com.example.table.entity.RestaurantTable;
import com.example.table.repository.TableRepo;



@Service
public class TableService {

	@Autowired
	private TableRepo repo;
	
	public RestaurantTable createTable(TableDTO table) {
		RestaurantTable rst = new RestaurantTable();
		rst.setTableNumber(table.getTableNumber());
		rst.setCapacity(table.getCap());
		return repo.save(rst);
	}
	public List<TableDTO> getAll(){
		List<RestaurantTable> rl = repo.findAll();
		List<TableDTO> dtoList = new ArrayList<>();
		for(RestaurantTable item:rl) {
			TableDTO dto = new TableDTO(item.getTableNumber(),item.getCapacity(),item.getId());
			dtoList.add(dto);
		}
		return dtoList;
		
	}
	public TableDTO getTableById(Long id) {
		RestaurantTable table = repo.findById(id).orElse(null);
		TableDTO dto = new TableDTO(table.getTableNumber(),table.getCapacity(),table.getId());
		return dto;
	}
}

