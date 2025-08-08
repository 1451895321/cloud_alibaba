package com.skywalk.zktx.filter;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.mapper.SysPermissionMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class DynamicUrlFilter extends OncePerRequestFilter {
    
    @Autowired
    private SysPermissionMapper permissionMapper;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 获取请求路径和方法
        String requestURI = request.getRequestURI();
        String method = request.getMethod();
        
        // 查询数据库获取该路径和方法对应的权限
        SysPermission permission = permissionMapper.selectByUrlAndMethod(requestURI, method);
        if (permission != null) {
            // 检查用户是否有该权限
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getAuthorities() != null) {
                boolean hasPermission = authentication.getAuthorities().stream()
                        .anyMatch(auth -> auth.getAuthority().equals(permission.getCode()));
                if (!hasPermission) {
                    throw new AccessDeniedException("没有访问权限");
                }
            }
        }
        
        filterChain.doFilter(request, response);
    }
}