package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.Stock;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 14518
* @description 针对表【t_stock_0】的数据库操作Service
* @createDate 2025-05-28 14:26:21
*/
public interface StockService extends IService<Stock> {
    /**
     * 扣减库存
     * @param productId 商品ID
     * @param quantity 数量
     * @return 是否成功
     */
    boolean deduct(Long productId, Integer quantity);


     void init();
}
