package com.skywalk.zktx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.service.SysUserService;
import com.skywalk.zktx.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Service实现
* @createDate 2025-05-08 17:23:35
*/
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
    implements SysUserService{

    @Override
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getUsername, username);
        SysUser sysUser = this.baseMapper.selectOne(queryWrapper);
        return sysUser;
    }
}




