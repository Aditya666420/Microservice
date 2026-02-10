package com.example.demo.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.MenuItem;
import com.example.demo.request.MenuUpdate;
import com.example.demo.service.MenuService;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService service;

    // VIEW MENU - ANY AUTHENTICATED USER
    @GetMapping
    public List<MenuItem> getMenu() {

        
        return service.getAll();
    }
    @GetMapping("/{id}")
    public MenuItem getMenuById(@PathVariable Long id) {

        
        MenuItem item = service.getById(id);
        return item;
    }
    @PutMapping("/{id}")
    public String updateMenu(@PathVariable Long id,@RequestBody MenuUpdate u,HttpServletRequest request) {
    	
    	 String role = request.getHeader("role");

         if (role == null || !role.equals("ADMIN")) {
             return "Only ADMIN can update menu items";
         }

        
        service.updateItem(id, u);
        return "Updated";
    }

    // ADD ITEM - ONLY ADMIN
    @PostMapping
    public String addMenuItem(@RequestBody MenuItem item,
                              HttpServletRequest request) {

        String role = request.getHeader("role");

        if (role == null || !role.equals("ADMIN")) {
            return "Only ADMIN can add menu items";
        }

        service.addItem(item);

        return "Menu Item Added Successfully";
    }

    // DELETE ITEM - ONLY ADMIN
    @DeleteMapping("/{id}")
    public String deleteMenuItem(@PathVariable Long id,
                                 HttpServletRequest request) {

        String role = request.getHeader("role");

        if (role == null || !role.equals("ADMIN")) {
            return "Only ADMIN can delete menu items";
        }

        service.deleteItem(id);

        return "Menu Item Deleted Successfully";
    }
}

