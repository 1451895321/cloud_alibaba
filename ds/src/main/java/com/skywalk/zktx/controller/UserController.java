package com.skywalk.zktx.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {


    @Autowired
    private SysUserService sysUserService;

    @GetMapping("/users")
    public IPage<SysUser> getUsers(
        @RequestParam(defaultValue = "1") int pageNum,
        @RequestParam(defaultValue = "10") int pageSize
    ) {
        return sysUserService.getUsersByPage(pageNum, pageSize);
    }
}