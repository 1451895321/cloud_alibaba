package com.skywalk.zktx.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.stereotype.Service;

import java.security.Permission;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Slf4j
@Service
public class DynamicPermissionService {


//    @Autowired
//    private PermissionMapper permissionMapper;

    public boolean hasPermission(String requestUrl, String requestMethod, Authentication authentication) {
        // 从数据库加载权限配置
//        List<Permission> permissions = permissionMapper.selectList(null);

        // 获取用户角色
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        Set<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        log.info("roles:{}",roles);

        // 检查权限
//        for (Permission permission : permissions) {
//            AntPathRequestMatcher matcher = new AntPathRequestMatcher(permission.getUrl(), permission.getMethod());
//            if (matcher.matches(new MockHttpServletRequest(requestMethod, requestUrl))) {
//                return permission.getRoles().stream().anyMatch(roles::contains);
//            }
//        }

        return false;
    }
}