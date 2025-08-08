package com.skywalk.zktx.service;

import com.skywalk.zktx.domain.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import com.skywalk.zktx.dto.OrderDTO;

import java.util.List;

/**
* @author 14518
* @description 针对表【t_order_0】的数据库操作Service
* @createDate 2025-05-28 14:22:15
*/
public interface OrderService extends IService<Order> {
    /**
     * 创建订单
     * @param orderDTO 订单DTO
     * @return 订单ID
     */
    String createOrder(OrderDTO orderDTO);
}
