package com.skywalk.zktx.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.service.SysPermissionService;
import com.skywalk.zktx.mapper.SysPermissionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_permission】的数据库操作Service实现
* @createDate 2025-05-08 17:23:35
*/
@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission>
    implements SysPermissionService{

    @Autowired
    private SysPermissionMapper sysPermissionMapper;

    @Override
    public List<SysPermission> findByRoleId(Long id) {
        return sysPermissionMapper.findByRoleId(id);
    }


    @Override
    public List<String> findPermissionsByUrl(String requestURI) {
        return sysPermissionMapper.findUserPermissionsByUrl(requestURI);
    }
}




