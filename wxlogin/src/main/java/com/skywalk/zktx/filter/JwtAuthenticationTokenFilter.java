package com.skywalk.zktx.filter;

import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.service.wxlogin.UserDetailsServiceImpl;
import com.skywalk.zktx.util.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

//    @Autowired
//    private RedisCache redisCache;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 获取token
        String token = request.getHeader(jwtUtils.getTokenHeader());
        if (StringUtils.isEmpty(token) || !token.startsWith(jwtUtils.getTokenPrefix())) {
            filterChain.doFilter(request, response);
            return;
        }
        
        // 解析token
        token = token.replace(jwtUtils.getTokenPrefix(), "");
        String username;
        try {
            username = jwtUtils.getUserNameFromToken(token);
        } catch (Exception e) {
            filterChain.doFilter(request, response);
            return;
        }
        
        // 从redis中获取用户信息
//        String redisKey = "login:" + username;
//        LoginUser loginUser = redisCache.getCacheObject(redisKey);
        LoginUser loginUser =(LoginUser) userDetailsService.loadUserByUsername(username);
        if (Objects.isNull(loginUser)) {
            filterChain.doFilter(request, response);
            return;
        }
        
        // 存入SecurityContextHolder
        UsernamePasswordAuthenticationToken authenticationToken =
            new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        
        filterChain.doFilter(request, response);
    }
}