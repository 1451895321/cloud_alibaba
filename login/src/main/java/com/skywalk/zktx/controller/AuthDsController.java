package com.skywalk.zktx.controller;

import com.skywalk.zktx.dto.RegisterDto;
import com.skywalk.zktx.service.login.AuthServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthDsController {
    
    @Autowired
    private AuthServiceImpl authService;
    
    @PostMapping("/login")
    public String login(@RequestBody RegisterDto loginDto) {
        String token = authService.login(loginDto.getUsername(), loginDto.getPassword());
        return token;
    }
    
    @PostMapping("/register")
    public void register(@RequestBody RegisterDto registerDto) {
        authService.register(registerDto);
    }
    
    @PostMapping("/logout")
    public void logout() {
        authService.logout();
    }
}