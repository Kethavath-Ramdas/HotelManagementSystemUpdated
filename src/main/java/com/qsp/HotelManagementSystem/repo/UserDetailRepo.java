package com.qsp.HotelManagementSystem.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.HotelManagementSystem.dto.UserDetail;

public interface UserDetailRepo extends JpaRepository<UserDetail, Long> {

    Optional<UserDetail> findByUsername(String username);
}