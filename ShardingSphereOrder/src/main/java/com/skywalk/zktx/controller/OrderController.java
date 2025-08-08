package com.skywalk.zktx.controller;


import com.alibaba.nacos.api.model.v2.Result;
import com.skywalk.zktx.dto.OrderDTO;
import com.skywalk.zktx.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    
    @PostMapping("/create")
    public Result<String> createOrder(@RequestBody OrderDTO orderDTO) {
        String orderNo = orderService.createOrder(orderDTO);
        return Result.success(orderNo);
    }
}