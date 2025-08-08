package com.skywalk.zktx.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skywalk.zktx.config.SnowflakeIdGenerator;
import com.skywalk.zktx.domain.Order;
import com.skywalk.zktx.dto.OrderDTO;
import com.skywalk.zktx.dto.OrderItemDTO;
import com.skywalk.zktx.feign.StockFeignClient;
import com.skywalk.zktx.service.OrderService;
import com.skywalk.zktx.mapper.OrderMapper;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
* @author 14518
* @description 针对表【t_order_0】的数据库操作Service实现
* @createDate 2025-05-28 14:22:15
*/
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order>
    implements OrderService{

    @Autowired
    private  OrderMapper orderMapper;
    @Autowired
    private  SnowflakeIdGenerator idGenerator;
    @Autowired
    private StockFeignClient stockFeignClient;



    @Override
    @GlobalTransactional(name = "create-order", rollbackFor = Exception.class)
    public String createOrder(OrderDTO orderDTO) {
        // 1. 生成订单编号
        String orderNo = String.valueOf(idGenerator.nextId());

        // 2. 扣减库存 (RPC调用)
        for (OrderItemDTO item : orderDTO.getItems()) {
            Boolean result = stockFeignClient.deduct(item.getProductId(), item.getQuantity());
            if (!result) {
                throw new RuntimeException("扣减库存失败: " );
            }
        }

        // 3. 创建订单
        Order order = new Order();
        order.setId(IdUtil.getSnowflakeNextId());
        order.setOrderNo(orderNo);
        order.setUserId(orderDTO.getUserId());
        order.setProductId(orderDTO.getItems().get(0).getProductId()); // 假设只有一个商品
        order.setCount(orderDTO.getItems().get(0).getQuantity());
        order.setAmount(orderDTO.getTotalAmount());
        order.setStatus(0); // 待支付
        order.setCreateTime(new Date());
        order.setUpdateTime(new Date());
        this.save(order);

        return orderNo;
    }
}




