package com.skywalk.zktx.service.impl;

import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.Stock;
import com.skywalk.zktx.service.StockService;
import com.skywalk.zktx.mapper.StockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
* @author 14518
* @description 针对表【t_stock】的数据库操作Service实现
* @createDate 2025-05-29 14:36:18
*/
@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock>
    implements StockService{

    @Autowired
    private  StockMapper stockMapper;



    @Override
    @Transactional
    public boolean deductStock(Long productId, Integer count) {
        UpdateWrapper<Stock> updateWrapper = new UpdateWrapper<>();
        updateWrapper.setSql("used = used + " + count)
                .set("update_time", new Date())
                .eq("product_id", productId)
                .ge("total - used", count); // 确保剩余库存 >= count
        boolean b = stockMapper.update(null, updateWrapper) > 0;
        return b;
    }


    @Transactional
    public void init(){
        for (int i = 1; i <= 10; i++) {
            Stock stock = new Stock();
            stock.setTotal(100);
            stock.setUsed(0);
            stock.setCreateTime(new Date());
            stock.setUpdateTime(new Date());

            stock.setProductId(Convert.toLong(i));


            stockMapper.insert(stock);

        }


    }
}




