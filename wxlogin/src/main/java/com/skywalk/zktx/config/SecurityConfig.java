package com.skywalk.zktx.config;

import com.skywalk.zktx.filter.JwtAccessDeniedHandlerImpl;
import com.skywalk.zktx.filter.JwtAuthenticationEntryPointImpl;
import com.skywalk.zktx.filter.DynamicUrlFilter;
import com.skywalk.zktx.filter.JwtAuthenticationTokenFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    
    @Autowired
    private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;
    
    @Autowired
    private DynamicUrlFilter dynamicUrlFilter;
    
    @Autowired
    private JwtAuthenticationEntryPointImpl unauthorizedHandler;
    
    @Autowired
    private JwtAccessDeniedHandlerImpl accessDeniedHandlerImpl;


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF
            .csrf(csrf -> csrf.disable())
            // 认证失败和权限不足处理器
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint(unauthorizedHandler)
                .accessDeniedHandler(accessDeniedHandlerImpl)
            )
            // 不通过Session获取SecurityContext
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth
                // 允许匿名访问的接口
                .requestMatchers(
                    "/auth/login",
                    "/auth/register",
                    "/auth/wx/login",
                    "/auth/wx/register",
                        "/auth/wx/**",
                        "/doc.html",
                        "/webjars/**",
                        "/v3/api-docs/**",
                        "/swagger-resources",
                        "/swagger-resources/**",
                        "/favicon.ico"
                ).permitAll()
                // 其他所有请求都需要认证
                .anyRequest().authenticated()
            )
        ;
        
        // 添加JWT filter
        http.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);
        // 添加动态权限filter
        http.addFilterBefore(dynamicUrlFilter, FilterSecurityInterceptor.class);


        return http.build();
    }
    


}