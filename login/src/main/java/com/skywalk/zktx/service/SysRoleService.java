package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.SysRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_role】的数据库操作Service
* @createDate 2025-05-08 17:23:36
*/
public interface SysRoleService extends IService<SysRole> {

    List<SysRole> findByUsername(String username);
}
