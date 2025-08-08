package com.skywalk.zktx.controller;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.dto.Result;
import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.service.SysUserService;
import com.skywalk.zktx.util.SecurityHandleUtils;
import com.thoughtworks.xstream.core.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@Slf4j
// UserController.java
@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private SysUserService userService;
    
    @GetMapping("/info")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result getUserInfo() {
        // 获取当前登录用户
        LoginUser loginUser = SecurityHandleUtils.getLoginUser();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info(JSONObject.toJSONString(authentication.getAuthorities()));
        log.info(JSONObject.toJSONString(authentication.getPrincipal()));
        log.info(JSONObject.toJSONString(authentication.getName()));

        return Result.success(JSONObject.toJSONString(loginUser));
    }
    
    @GetMapping("/list")
    @PreAuthorize("hasAuthority('user:list')")
    public Result getUserList(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        Page<SysUser> userPage = userService.page(page);
        
        return Result.success(userPage);
    }
    
    @PostMapping("/add")
    @PreAuthorize("hasAuthority('user:add')")
    public Result addUser(@RequestBody SysUser user) {
//        return userService.addUser(user);
        return Result.success();
    }
    
    @PutMapping("/edit")
    @PreAuthorize("hasAuthority('user:edit')")
    public Result editUser(@RequestBody SysUser user) {
//        return userService.editUser(user);
        return Result.success();
    }
    
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('user:delete')")
    public Result deleteUser(@PathVariable Long id) {
//        return userService.deleteUser(id);
        return Result.success();
    }
}