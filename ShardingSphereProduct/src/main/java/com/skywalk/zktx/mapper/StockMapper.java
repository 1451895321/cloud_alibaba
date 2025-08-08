package com.skywalk.zktx.mapper;

import com.skywalk.zktx.domain.Stock;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
* @author 14518
* @description 针对表【t_stock_0】的数据库操作Mapper
* @createDate 2025-05-28 14:26:21
* @Entity com.skywalk.zktx.domain.Stock
*/
@Mapper
public interface StockMapper extends BaseMapper<Stock> {
    int deduct(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}




