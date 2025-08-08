package com.skywalk.zktx.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("")
public class ResourceController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Public Hello World!";
    }

    @GetMapping("/secure/hello")
    public String secureHello() {
        return "Secure Hello World!";
    }

    @GetMapping("/secure/user")
    public Map<String, Object> userInfo(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
            "username", jwt.getSubject(),
            "claims", jwt.getClaims()
        );
    }
}