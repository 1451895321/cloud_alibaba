package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_role(角色表)】的数据库操作Mapper
* @createDate 2025-06-12 10:51:34
* @Entity com.skywalk.zktx.domain.SysRole
*/
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {


    @Select("SELECT p.* FROM sys_permission p " +
            "LEFT JOIN sys_role_permission rp ON p.id = rp.permission_id " +
            "WHERE rp.role_id = #{roleId}")
    List<SysPermission> selectPermissionsByRoleId(Long roleId);

    @Select("SELECT * FROM sys_role WHERE code = #{code}")
    SysRole selectByCode(String code);
}




