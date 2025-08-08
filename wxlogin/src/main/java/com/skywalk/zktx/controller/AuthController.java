package com.skywalk.zktx.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import com.skywalk.zktx.dto.LoginDto;
import com.skywalk.zktx.dto.RegisterDto;
import com.skywalk.zktx.entity.ContextUser;
import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.entity.PermissionCheckDTO;
import com.skywalk.zktx.entity.ResponseResult;
import com.skywalk.zktx.service.wxlogin.IAuthService;
import com.skywalk.zktx.util.JwtUtils;
import com.skywalk.zktx.util.SecurityHandleUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private IAuthService authService;

    @Autowired
    private JwtUtils jwtUtils;
    
    @PostMapping("/login")
    public ResponseResult<String> login(@RequestBody LoginDto loginDto) {
        return ResponseResult.success(authService.login(loginDto));
    }
    
    @PostMapping("/register")
    public  ResponseResult<Void> register(@RequestBody RegisterDto registerDto) {
         authService.register(registerDto);
        return ResponseResult.success();
    }
    
    @PostMapping("/logout")
    public ResponseResult<Void> logout() {
         authService.logout();
        return ResponseResult.success();
    }


    @PostMapping("/validateToken")
    public ResponseResult<Boolean> validateToken(@RequestHeader("Authorization") String token) {
        try {
            token = token.replace(jwtUtils.getTokenPrefix(), "");
            String username = jwtUtils.getUserNameFromToken(token);
            boolean isValid = jwtUtils.validateToken(token);
            return ResponseResult.success(isValid);
        } catch (Exception e) {
            return ResponseResult.success(false);
        }
    }

    @PostMapping("/checkPermission")
    public ResponseResult<Boolean> checkPermission(
            @RequestHeader("Authorization") String token,
            @RequestBody PermissionCheckDTO permissionCheckDTO) {

        try {
            token = token.replace(jwtUtils.getTokenPrefix(), "");
            String username = jwtUtils.getUserNameFromToken(token);
            boolean hasPermission = authService.checkPermission(username,
                    permissionCheckDTO.getUrl(), permissionCheckDTO.getMethod());
            return ResponseResult.success(hasPermission);
        } catch (Exception e) {
            return ResponseResult.success(false);
        }
    }

    @PostMapping("/getUserDetails")
    public ResponseResult<ContextUser> getUserDetails(
            @RequestHeader("Authorization") String token) {

        try {
            token = token.replace(jwtUtils.getTokenPrefix(), "");
            LoginUser loginUser = SecurityHandleUtils.getLoginUser();
            ContextUser contextUser = new ContextUser();
            contextUser.setUsername(loginUser.getUsername());
            List<String> collect = loginUser.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());
            contextUser.setAuthoritiesHeader(CollUtil.join(collect,","));


            return ResponseResult.success(contextUser);
        } catch (Exception e) {
            return ResponseResult.fail("获取信息失败");
        }
    }
}