package com.qsp.HotelManagementSystem.controler;
	import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.HotelManagementSystem.dto.AuthRequest;
import com.qsp.HotelManagementSystem.security.JwtUtil;

	@RestController
	@RequestMapping("/auth")
	public class AuthController {

	    @Autowired
	    private AuthenticationManager authenticationManager;

	    @Autowired
	    private JwtUtil jwtUtil;

	    // 🔐 COMMON LOGIN FOR ALL USERS
	    @PostMapping("/login")
	    public ResponseEntity<String> login(@RequestBody AuthRequest request) {

	        Authentication auth = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                request.getUsername(),
	                request.getPassword()
	            )
	        );

	        String token = jwtUtil.generateToken(request.getUsername());
	        return ResponseEntity.ok(token);
	    }
	}


