package com.qsp.HotelManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.HotelManagementSystem.dto.Customer;

public interface Customerrepo extends JpaRepository<Customer, Integer>{

}
