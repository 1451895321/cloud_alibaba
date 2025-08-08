package com.skywalk.zktx.controller;

import com.skywalk.zktx.service.login.ProtectedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/protected")
public class ProtectedController {

    @Autowired
    private ProtectedService protectedService;

    @GetMapping("/admin/read")
    public String adminRead(Model model) {
        model.addAttribute("message", protectedService.adminRead());
        return "protected";
    }

    @GetMapping("/user/write")
    public String userWrite(Model model) {
        model.addAttribute("message", protectedService.userWrite());
        return "protected";
    }
}