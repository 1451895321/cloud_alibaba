package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Service
* @createDate 2025-05-08 17:23:35
*/
public interface SysUserService extends IService<SysUser> {

    SysUser findByUsername(String username);
}
