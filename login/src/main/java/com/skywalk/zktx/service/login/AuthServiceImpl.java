package com.skywalk.zktx.service.login;

import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.domain.SysUserRole;
import com.skywalk.zktx.dto.RegisterDto;
import com.skywalk.zktx.service.SysUserRoleService;
import com.skywalk.zktx.service.SysUserService;
import com.skywalk.zktx.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysUserRoleService sysUserRoleService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public String login(String username, String password) {
        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(username, password);
            
            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            return jwtUtil.generateToken(userDetails);
        } catch (Exception e) {
            throw new RuntimeException("用户名或密码错误");
        }
    }
    
    public void register(RegisterDto registerDto) {
        if (sysUserService.findByUsername(registerDto.getUsername()) != null) {
            throw new RuntimeException("用户名已存在");
        }
        
        SysUser user = new SysUser();
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setEnabled(true);
        sysUserService.save(user);

        SysUserRole sysUserRole = new SysUserRole();
        sysUserRole.setUserId(user.getId());
        sysUserRole.setRoleId(2L);

        sysUserRoleService.save(sysUserRole);
    }
    
    public void logout() {
//        SecurityContextHolder.clearContext();
    }
}