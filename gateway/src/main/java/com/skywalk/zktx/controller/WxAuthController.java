package com.skywalk.zktx.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// 192.168.9.32
@Slf4j
@RestController
@RequestMapping("/test")
public class WxAuthController {

    @PostMapping("/test")
    public String wxLogin() {
        return "===========================";
    }



}