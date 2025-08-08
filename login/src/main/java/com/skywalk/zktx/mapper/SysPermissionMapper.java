package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysPermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_permission】的数据库操作Mapper
* @createDate 2025-05-08 17:23:35
* @Entity com.skywalk.zktx.domain.SysPermission
*/
@Mapper
public interface SysPermissionMapper extends BaseMapper<SysPermission> {

    List<SysPermission> findByRoleId(@Param("roleId") Long id);


    List<String> findUserPermissionsByUrl(@Param("requestURI") String requestURI);
}




