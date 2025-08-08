package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14518
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-05-19 15:51:48
* @Entity com.skywalk.zktx.domain.SysUser
 *
 *指令编号 ，车辆编号，堆场编号，   作业目标贝位，作业目标经纬度 ，作业开始时间，指令状态
 * 指令 作业  港口
*/
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}




