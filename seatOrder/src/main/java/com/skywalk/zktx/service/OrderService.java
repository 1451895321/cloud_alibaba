package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
* @author 14518
* @description 针对表【t_order】的数据库操作Service
* @createDate 2025-05-29 14:29:14
*/
public interface OrderService extends IService<Order> {
    boolean createOrderSeata(Long userId, Long productId, Integer count, BigDecimal amount, @NotNull Integer error);

    boolean createOrder(Long userId, Long productId, Integer stockCount, BigDecimal bigDecimal, @NotNull Integer error);
}
