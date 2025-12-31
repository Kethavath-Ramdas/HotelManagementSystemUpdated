package com.qsp.HotelManagementSystem.controler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.qsp.HotelManagementSystem.dto.UserDetail;
import com.qsp.HotelManagementSystem.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<UserDetail> register(
            @RequestBody UserDetail userDetail) {

        UserDetail savedUser = userService.register(userDetail);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ LOGIN USER + GENERATE JWT
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody UserDetail userDetail) {

        String token = userService.login(userDetail);
        return ResponseEntity.ok(token);
    }

    // ✅ GET SESSION ID
    @GetMapping("/session")
    public ResponseEntity<String> getSessionId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null) {
            return ResponseEntity.ok("No active session");
        }

        return ResponseEntity.ok("Session ID : " + session.getId());
    }

    // ✅ GET CSRF TOKEN
    @GetMapping("/csrf")
    public ResponseEntity<CsrfToken> getCsrfToken(HttpServletRequest request) {
        CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        return ResponseEntity.ok(csrfToken);
    }
}
