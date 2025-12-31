package com.qsp.HotelManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.HotelManagementSystem.dto.Manager;

public interface Managerrepo extends JpaRepository<Manager, Integer> {

}
