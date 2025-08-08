package com.skywalk.zktx.config;

import cn.hutool.system.UserInfo;
import com.alibaba.fastjson2.JSONObject;
import com.skywalk.zktx.entity.ContextUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserInfoAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // 从请求头获取用户信息
        ContextUser contextUser = JSONObject.parseObject(request.getHeader("X-User-Info"), ContextUser.class);
        String username = contextUser.getUsername();
        String authoritiesHeader = contextUser.getAuthoritiesHeader();
        
        // 如果有用户信息，创建并设置认证对象
        if (username != null && !username.isEmpty() && authoritiesHeader != null && !authoritiesHeader.isEmpty()) {
            List<String> authorities = Arrays.asList(authoritiesHeader.split(","));
            
            // 创建权限集合
            List<SimpleGrantedAuthority> grantedAuthorities = authorities.stream()
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
            
            // 创建认证对象
            UsernamePasswordAuthenticationToken authentication = 
                    new UsernamePasswordAuthenticationToken(username, null, grantedAuthorities);
            
            // 设置到SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        
        filterChain.doFilter(request, response);
    }
}  