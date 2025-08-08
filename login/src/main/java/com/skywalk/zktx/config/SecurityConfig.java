package com.skywalk.zktx.config;

import com.skywalk.zktx.filter.DynamicUrlFilter;
import com.skywalk.zktx.filter.JwtAccessDeniedHandler;
import com.skywalk.zktx.filter.JwtAuthenticationEntryPoint;
import com.skywalk.zktx.filter.JwtAuthenticationFilter;
import com.skywalk.zktx.service.login.CustomUserDetailsService;
import com.skywalk.zktx.util.JwtUtil;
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
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {



    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private CustomUserDetailsService customUserDetailsService;


    @Autowired
    private JwtAuthenticationEntryPoint unauthorizedHandler;
    @Autowired
    private JwtAccessDeniedHandler accessDeniedHandler;
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    @Autowired
    private DynamicUrlFilter dynamicUrlFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
//        return http.getSharedObject(AuthenticationManagerBuilder.class)
//               .userDetailsService(customUserDetailsService)
//               .passwordEncoder(passwordEncoder())
//               .build();
//    }
//@Bean
//public AuthenticationManager authenticationManagerBean() throws Exception {
//    var authProvider = new DaoAuthenticationProvider();
//    authProvider.setUserDetailsService(customUserDetailsService);
//    authProvider.setPasswordEncoder(passwordEncoder());
//    return new ProviderManager(authProvider);
//}

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
           .csrf(csrf -> csrf.disable())
                .exceptionHandling(exception -> exception
                        .accessDeniedHandler(accessDeniedHandler)
                        .authenticationEntryPoint(unauthorizedHandler)
                )
           .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
           .authorizeHttpRequests(authz -> authz
                    .requestMatchers(
                            "/",
                            "/auth/login",
                            "/auth/register",
                            "/login",
//                            "/home",
                            "/register",
                            "/static/**",
                            "/favicon.ico",
                            "/api/public/**"

                    ).permitAll()
                    .anyRequest().authenticated()
            )
//           .formLogin(form -> form
//                    .loginPage("/login")
//                    .defaultSuccessUrl("/home")
//                    .permitAll()
//            )
//           .logout(logout -> logout.permitAll())

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(dynamicUrlFilter, FilterSecurityInterceptor.class)
           .build();
    }

}    