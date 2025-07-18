package com.example.menu.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.menu.entity.MenuItem;



public interface MenuRepo extends JpaRepository<MenuItem,Long> {

}

