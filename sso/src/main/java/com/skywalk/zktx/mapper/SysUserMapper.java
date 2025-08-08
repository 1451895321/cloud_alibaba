package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-04-23 09:50:44
* @Entity com.skywalk.zktx.domain.SysUser
*/
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    @Select("SELECT * FROM sys_user WHERE username = #{username}")
    SysUser findByUsername(String username);

    @Select("SELECT r.* FROM sys_role r " +
            "JOIN sys_user_role ur ON r.id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    List<SysRole> findRolesByUserId(Long userId);
}




