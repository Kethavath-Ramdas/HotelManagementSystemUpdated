package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dto.UserDetail;
import com.qsp.HotelManagementSystem.repo.UserDetailRepo;

@Service
public class UserService {

	@Autowired
	private UserDetailRepo userDetailRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JWTService jwtService;

	@Autowired
	private AuthenticationManager authenticationManager;

	// ✅ REGISTER
	public UserDetail register(UserDetail userDetail) {

		userDetail.setPassword(passwordEncoder.encode(userDetail.getPassword()));

		// ✅ DEFAULT ROLE
		if (userDetail.getRole() == null) {
			userDetail.setRole("ROLE_USER");
		}

		return userDetailRepo.save(userDetail);
	}
	//login 
	public String login(UserDetail userDetail) {

	    Authentication authentication =
	        authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                userDetail.getUsername(),
	                userDetail.getPassword()
	            )
	        );

	    if (authentication.isAuthenticated()) {

	        UserDetail user = userDetailRepo
	                .findByUsername(userDetail.getUsername())
	                .orElseThrow();

	        // ✅ PASS ROLE AS STRING
	        return jwtService.generateToken(user.getUsername());

	    }

	    throw new RuntimeException("Invalid username or password");
	}
}





