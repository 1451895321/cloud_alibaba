package com.skywalk.zktx.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.skywalk.zktx.domain.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Service
* @createDate 2025-05-19 15:51:48
*/
public interface SysUserService extends IService<SysUser> {

    IPage<SysUser> getUsersByPage(int pageNum, int pageSize);
}
