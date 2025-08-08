package com.skywalk.zktx.service.impl;
import java.util.Date;

import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.Stock;
import com.skywalk.zktx.service.StockService;
import com.skywalk.zktx.mapper.StockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
* @author 14518
* @description 针对表【t_stock_0】的数据库操作Service实现
* @createDate 2025-05-28 14:26:21
*/
@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock>
    implements StockService{

    @Autowired
    private  StockMapper stockMapper;

    @Override
    @Transactional
    public boolean deduct(Long productId, Integer quantity) {
        // 查询库存
        Stock stock = this.getOne(new QueryWrapper<Stock>()
                .eq("product_id", productId));

        if (stock == null) {
            throw new RuntimeException("商品不存在");
        }

        if (stock.getStockCount() < quantity) {
            throw new RuntimeException("库存不足");
        }

        // 扣减库存
        int affectedRows = this.baseMapper.deduct(productId, quantity);

        return affectedRows > 0;
    }

    @Transactional
    public void init(){
        for (int i = 1; i <= 10; i++) {
            Stock stock = new Stock();
            stock.setProductId(Convert.toLong(i));
            stock.setStockCount(10);
            stock.setFrozenStock(0);
            stock.setCreateTime(new Date());
            stock.setUpdateTime(new Date());
            this.baseMapper.insert(stock);

        }


    }
}




