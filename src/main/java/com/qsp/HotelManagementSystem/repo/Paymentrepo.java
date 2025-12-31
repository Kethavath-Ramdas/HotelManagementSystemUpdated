package com.qsp.HotelManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.HotelManagementSystem.dto.Payment;

public interface Paymentrepo extends JpaRepository<Payment, Integer>{

}
