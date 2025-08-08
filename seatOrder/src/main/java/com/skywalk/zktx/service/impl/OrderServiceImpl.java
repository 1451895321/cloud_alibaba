package com.skywalk.zktx.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.domain.Order;
import com.skywalk.zktx.feign.StockFeignClient;
import com.skywalk.zktx.service.OrderService;
import com.skywalk.zktx.mapper.OrderMapper;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
* @author 14518
* @description 针对表【t_order】的数据库操作Service实现
* @createDate 2025-05-29 14:29:14
*/
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order>
    implements OrderService{


    @Autowired
    private  StockFeignClient stockFeignClient;


    @Override
    // 测试权限 暂时 屏蔽
//    @GlobalTransactional(name = "create-order-tx", rollbackFor = Exception.class)
    public boolean createOrderSeata(Long userId, Long productId, Integer count, BigDecimal amount, Integer error) {

        // 2. 创建订单
        Order order = new Order();
        order.setOrderNo(UUID.randomUUID().toString().replace("-", ""));
        order.setUserId(userId);
        order.setProductId(productId);
        order.setCount(count);
        order.setAmount(amount);
        order.setStatus(1); // 已创建

       save(order);

        stockFeignClient.deductStock(productId, count);
        if(ObjectUtil.equals(error,1)) {
            throw new RuntimeException("处理订单 出现错误 =========");
        }
        return true;
    }


    @Transactional
    @Override
    public boolean createOrder(Long userId, Long productId, Integer count, BigDecimal amount,Integer error) {

        // 2. 创建订单
        Order order = new Order();
        order.setOrderNo(UUID.randomUUID().toString().replace("-", ""));
        order.setUserId(userId);
        order.setProductId(productId);
        order.setCount(count);
        order.setAmount(amount);
        order.setStatus(1); // 已创建

        save(order);

        stockFeignClient.deductStock(productId, count);
        if(ObjectUtil.equals(error,1)) {
            throw new RuntimeException("处理订单 出现错误 =========");
        }
        return true;
    }
}




