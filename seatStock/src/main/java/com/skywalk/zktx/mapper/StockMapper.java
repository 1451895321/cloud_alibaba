package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.Stock;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14518
* @description 针对表【t_stock】的数据库操作Mapper
* @createDate 2025-05-29 14:36:18
* @Entity com.skywalk.zktx.domain.Stock
*/
@Mapper
public interface StockMapper extends BaseMapper<Stock> {

}




