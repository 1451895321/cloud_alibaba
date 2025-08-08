package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.SysPermission;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_permission】的数据库操作Service
* @createDate 2025-05-08 17:23:35
*/
public interface SysPermissionService extends IService<SysPermission> {

    List<SysPermission> findByRoleId(Long id);


    List<String> findPermissionsByUrl(String requestURI);
}
