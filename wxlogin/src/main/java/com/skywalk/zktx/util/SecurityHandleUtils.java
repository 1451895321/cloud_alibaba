package com.skywalk.zktx.util;

import cn.hutool.core.collection.CollStreamUtil;
import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.entity.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

public class SecurityHandleUtils {
    
    public static LoginUser getLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new RuntimeException("无法获取当前用户");
        }
        return (LoginUser) authentication.getPrincipal();
    }
    
    public static boolean isAdmin() {
        LoginUser loginUser = getLoginUser();
        return loginUser.getUser().getRoles().stream()
                .anyMatch(role -> "ROLE_ADMIN".equals(role.getCode()));
    }
    
    public static String getUsername() {
        return getLoginUser().getUsername();
    }


    public static boolean hasPermission(String permission) {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return false;
        }
        List<String> list = CollStreamUtil.toList(loginUser.getPermissions(), SysPermission::getCode);

        return list.contains(permission);
    }
}