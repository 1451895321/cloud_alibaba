package com.skywalk.zktx.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.service.SysRoleService;
import com.skywalk.zktx.mapper.SysRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_role】的数据库操作Service实现
* @createDate 2025-05-08 17:23:36
*/
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole>
    implements SysRoleService{

    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Override
    public List<SysRole> findByUsername(String username) {
        return sysRoleMapper.findByUsername(username);
    }
}




