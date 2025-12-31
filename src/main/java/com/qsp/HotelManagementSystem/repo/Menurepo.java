package com.qsp.HotelManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.HotelManagementSystem.dto.Menu;

public interface Menurepo extends JpaRepository<Menu, Integer> {

}
