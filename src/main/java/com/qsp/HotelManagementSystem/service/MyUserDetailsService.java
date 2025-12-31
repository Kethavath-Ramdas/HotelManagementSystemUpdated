package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.config.SecurityConfig.UserPrincipal;
import com.qsp.HotelManagementSystem.dto.UserDetail;
import com.qsp.HotelManagementSystem.repo.UserDetailRepo;
@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserDetailRepo userDetailRepo;
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
    	UserDetail userDetail = userDetailRepo.findByUsername(username)
    	        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new UserPrincipal(userDetail);
    }
}
