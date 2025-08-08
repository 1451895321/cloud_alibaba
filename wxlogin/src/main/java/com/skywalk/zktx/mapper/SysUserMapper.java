package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_user(用户表)】的数据库操作Mapper
* @createDate 2025-06-12 10:51:34
* @Entity com.skywalk.zktx.domain.SysUser
*/
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    @Select("SELECT r.* FROM sys_role r " +
            "LEFT JOIN sys_user_role ur ON r.id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    List<SysRole> selectRolesByUserId(Long userId);

    @Select("SELECT * FROM sys_user WHERE username = #{username}")
    SysUser selectByUsername(String username);

    @Select("SELECT * FROM sys_user WHERE openid = #{openid}")
    SysUser selectByOpenid(String openid);
}




