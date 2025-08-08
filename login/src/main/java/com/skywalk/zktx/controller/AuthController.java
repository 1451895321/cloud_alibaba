package com.skywalk.zktx.controller;

import com.alibaba.fastjson2.JSONObject;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.domain.SysUserRole;
import com.skywalk.zktx.service.SysUserRoleService;
import com.skywalk.zktx.service.SysUserService;
import com.skywalk.zktx.service.login.CustomUserDetailsService;
import com.skywalk.zktx.util.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.Map;

@Controller
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysUserRoleService sysUserRoleService;

    @Autowired
    private UserDetailsService userDetailsService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam Map<String, String> registerRequest, Model model) {
        String username = registerRequest.get("username");
        String password = registerRequest.get("password");

        if (sysUserService.findByUsername(username) != null) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEnabled(true);
        sysUserService.save(user);
        SysUserRole sysUserRole = new SysUserRole();
        sysUserRole.setUserId(user.getId());
        sysUserRole.setRoleId(2L);

        sysUserRoleService.save(sysUserRole);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username, @RequestParam String password, Model model) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);
            log.info(token);
             authentication = SecurityContextHolder.getContext().getAuthentication();

             userDetails = (UserDetails) authentication.getPrincipal();
             log.info(JSONObject.toJSONString(userDetails));
             username = userDetails.getUsername();
             log.info(username);
            Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();
            log.info(authorities.toString());
            return "redirect:/home";
        } catch (Exception e) {
            log.error(e.getMessage());
            model.addAttribute("error", "Invalid username or password");
            return "register";
        }
    }

    @GetMapping("/home")
    public String home(Model model,@AuthenticationPrincipal UserDetails userDetails) {
        log.info(JSONObject.toJSONString(userDetails));
        return "home";
    }

    @GetMapping("/logout")
    public String logout() {
        SecurityContextHolder.clearContext();
        return "redirect:/login";
    }
}