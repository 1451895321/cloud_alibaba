package com.skywalk.zktx.service.wxlogin;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.mapper.SysPermissionMapper;
import com.skywalk.zktx.mapper.SysRoleMapper;
import com.skywalk.zktx.mapper.SysUserMapper;
import com.skywalk.zktx.service.SysPermissionService;
import com.skywalk.zktx.service.SysRoleService;
import com.skywalk.zktx.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysPermissionMapper permissionMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 查询用户
        SysUser user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 查询用户角色
        List<SysRole> roles = userMapper.selectRolesByUserId(user.getId());
        user.setRoles(roles);

        // 查询用户权限
        List<SysPermission> permissions = permissionMapper.selectPermissionsByUserId(user.getId());

        return new LoginUser(user, permissions);
    }
}