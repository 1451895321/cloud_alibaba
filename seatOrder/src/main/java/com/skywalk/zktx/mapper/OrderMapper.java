package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.Order;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14518
* @description 针对表【t_order】的数据库操作Mapper
* @createDate 2025-05-29 14:29:14
* @Entity com.skywalk.zktx.domain.Order
*/
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

}




