package com.skywalk.zktx.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.service.SysUserService;
import com.skywalk.zktx.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Service实现
* @createDate 2025-05-19 15:51:48
*/
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
    implements SysUserService{

    @Override
    public IPage<SysUser> getUsersByPage(int pageNum, int pageSize) {

        // 创建分页对象，传入页码和每页数量
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        // 调用selectPage方法执行分页查询
        return this.baseMapper.selectPage(page, null);

    }
}




