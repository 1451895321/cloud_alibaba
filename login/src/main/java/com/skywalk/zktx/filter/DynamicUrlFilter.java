package com.skywalk.zktx.filter;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.lang.generator.UUIDGenerator;
import cn.hutool.core.util.IdUtil;
import com.skywalk.zktx.service.SysPermissionService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.AuthorizationServiceException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DynamicUrlFilter extends OncePerRequestFilter {
    
    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private JwtAccessDeniedHandler accessDeniedHandler;
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // 获取当前请求的URL和方法
        String requestURI = request.getRequestURI();
        String method = request.getMethod();
        // 查询数据库获取该URL需要的权限
        List<String> requiredPermissions = permissionService.findPermissionsByUrl(requestURI);
        
        if (!requiredPermissions.isEmpty()) {
            // 获取当前用户的权限
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                filterChain.doFilter(request, response);
                return;
            }
            
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
            Set<String> userPermissions = authorities.stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toSet());
            
            // 检查用户是否有访问权限
            boolean hasPermission = requiredPermissions.stream()
                    .anyMatch(userPermissions::contains);
            
            if (!hasPermission) {
                // 直接返回 403，不清除 SecurityContext
//                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
//                accessDeniedHandler.handle(request, response, new AccessDeniedException("Access Denied"));
//                return;
                throw new AccessDeniedException ("Access Denied");
//                throw new InsufficientAuthenticationException("AuthenticationException");
            }
        }
        
        filterChain.doFilter(request, response);
    }
}