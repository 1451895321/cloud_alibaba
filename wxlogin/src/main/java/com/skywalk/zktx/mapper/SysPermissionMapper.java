package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysPermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_permission(权限表)】的数据库操作Mapper
* @createDate 2025-06-12 10:51:34
* @Entity com.skywalk.zktx.domain.SysPermission
*/
@Mapper
public interface SysPermissionMapper extends BaseMapper<SysPermission> {
    @Select("SELECT p.* FROM sys_permission p " +
            "LEFT JOIN sys_role_permission rp ON p.id = rp.permission_id " +
            "LEFT JOIN sys_user_role ur ON rp.role_id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    List<SysPermission> selectPermissionsByUserId(Long userId);

    @Select("SELECT * FROM sys_permission WHERE url = #{requestURI} and method = #{method} ")
    SysPermission selectByUrlAndMethod(String requestURI, String method);
}




