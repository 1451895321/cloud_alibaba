package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 14518
* @description 针对表【sys_role】的数据库操作Mapper
* @createDate 2025-05-08 17:23:36
* @Entity com.skywalk.zktx.domain.SysRole
*/
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {

    List<SysRole> findByUsername(@Param("username") String username);
}




