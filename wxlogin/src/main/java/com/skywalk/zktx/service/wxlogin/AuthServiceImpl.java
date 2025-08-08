package com.skywalk.zktx.service.wxlogin;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.domain.SysUserRole;
import com.skywalk.zktx.dto.LoginDto;
import com.skywalk.zktx.dto.RegisterDto;
import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.mapper.SysPermissionMapper;
import com.skywalk.zktx.mapper.SysRoleMapper;
import com.skywalk.zktx.mapper.SysUserMapper;
import com.skywalk.zktx.mapper.SysUserRoleMapper;
import com.skywalk.zktx.util.JwtUtils;
import com.skywalk.zktx.util.SecurityHandleUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
public class AuthServiceImpl implements IAuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
//    @Autowired
//    private RedisCache redisCache;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private SysRoleMapper roleMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SysUserRoleMapper userRoleMapper;
    
    @Override
    public String login(LoginDto loginDto) {

        // 查询用户
        SysUser user = userMapper.selectByUsername(loginDto.getUsername());
        if (user == null) {
            return "用户名或密码错误";
        }

        // 验证密码
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            return "用户名或密码错误";
        }
        // 检查用户状态
        if (user.getStatus() != 1) {
            return "账号已禁用";
        }
        // 认证
        UsernamePasswordAuthenticationToken authenticationToken = 
            new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        if (Objects.isNull(authenticate)) {
            throw new RuntimeException("用户名或密码错误");
        }

        // TODO
        SecurityContextHolder.getContext().setAuthentication(authenticate);
        // 生成token
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();

        String username = loginUser.getUsername();
        String token = jwtUtils.generateToken(username);
        
        // 存入redis
//        String redisKey = "login:" + username;
//        redisCache.setCacheObject(redisKey, loginUser, jwtUtils.getExpiration(), TimeUnit.SECONDS);
        
        // 返回token
        Map<String, String> map = new HashMap<>();
        map.put("token", jwtUtils.getTokenPrefix() + token);
        return jwtUtils.getTokenPrefix() + token;
    }
    
    @Override
    public String register(RegisterDto registerDto) {
        // 检查用户名是否已存在
        if (userMapper.selectByUsername(registerDto.getUsername()) != null) {
            return "用户名已存在";
        }
        
        // 创建用户
        SysUser user = new SysUser();
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setStatus(1);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        
        userMapper.insert(user);
        
        // 分配默认角色
        SysRole role = roleMapper.selectByCode("ROLE_ADMIN");
        if (role != null) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(role.getId());
            userRole.setCreateTime(new Date());
            userRoleMapper.insert(userRole);
        }
        
        return "注册成功";
    }
    
    @Override
    public String logout() {
        // 获取当前用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        
        // 删除redis中的用户信息
        String username = loginUser.getUsername();
//        String redisKey = "login:" + username;
//        redisCache.deleteObject(redisKey);
        SecurityContextHolder.clearContext();
        return "退出成功";
    }
    @Autowired
    private SysPermissionMapper permissionMapper;

    public boolean checkPermission(String username, String url, String method) {
        // 查询数据库获取该路径和方法对应的权限
        SysPermission permission = permissionMapper.selectByUrlAndMethod(url, method);
        return SecurityHandleUtils.hasPermission(permission.getCode());

    }
}