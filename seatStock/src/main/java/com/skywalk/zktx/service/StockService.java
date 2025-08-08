package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.Stock;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 14518
* @description 针对表【t_stock】的数据库操作Service
* @createDate 2025-05-29 14:36:18
*/
public interface StockService extends IService<Stock> {
    boolean deductStock(Long productId, Integer count);


    void init();
}
