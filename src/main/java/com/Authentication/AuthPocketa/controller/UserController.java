package com.Authentication.AuthPocketa.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Authentication.AuthPocketa.entity.User;
import com.Authentication.AuthPocketa.service.RegisterUserService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/api/v1/user")
@RequiredArgsConstructor 
public class UserController {
    
    private final RegisterUserService registerUserService;

    @GetMapping ("/profile")
    public ResponseEntity<?> getUserProfile(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = registerUserService.findByEmail(email);

        return ResponseEntity.ok(user);
    }
}
