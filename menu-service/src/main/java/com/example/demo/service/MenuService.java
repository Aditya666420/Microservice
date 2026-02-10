package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MenuItem;
import com.example.demo.repo.MenuRepository;
import com.example.demo.request.MenuUpdate;

import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    @Autowired
    private MenuRepository repo;

    public MenuItem addItem(MenuItem item) {
        return repo.save(item);
    }

    public List<MenuItem> getAll() {
        return repo.findAll();
    }
    
    public MenuItem getById(Long id) {
    	MenuItem m = repo.findById(id).orElse(null);
    	return m;
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }
    public MenuItem updateItem(Long id,MenuUpdate u) {
    	
    	MenuItem item = repo.findById(id).orElse(null);
    	if(item!=null) {
    		item.setName(u.getName());
    		item.setPrice(u.getPrice());
    		return repo.save(item);
    	}
    	return null;
    	
    }
    
}

