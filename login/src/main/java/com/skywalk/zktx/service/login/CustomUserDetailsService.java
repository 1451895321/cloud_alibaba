package com.skywalk.zktx.service.login;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.service.SysPermissionService;
import com.skywalk.zktx.service.SysRoleService;
import com.skywalk.zktx.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysRoleService sysRoleService;

    @Autowired
    private SysPermissionService sysPermissionService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = sysUserService.findByUsername(username);
        if (sysUser == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        List<SysRole> sysRoleLists = sysRoleService.findByUsername(username);
        Collection<GrantedAuthority> authorities = new ArrayList<>();
        for (SysRole role : sysRoleLists) {
            authorities.add(new SimpleGrantedAuthority(role.getRoleName()));


            List<SysPermission> sysPermissions = sysPermissionService.findByRoleId(role.getId());
            for (SysPermission permission : sysPermissions) {
                authorities.add(new SimpleGrantedAuthority(permission.getPermissionName()));
            }
        }
        return new User(sysUser.getUsername(), sysUser.getPassword(), authorities);
    }
}