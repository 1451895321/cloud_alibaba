package com.skywalk.zktx.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.nacos.api.model.v2.Result;
import com.skywalk.zktx.req.StockItemReq;
import com.skywalk.zktx.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@Slf4j
@Tag(name = "订单", description = "订单")
@RestController
@RequestMapping("/order")
public class OrderController {
    
    private final OrderService orderService;
    
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(summary = "全局事务 下单扣减库存 ", description = "全局事务 下单扣减库存")
    @PostMapping("/create-seata")
    public boolean createOrderSeata(@RequestBody @Valid StockItemReq stockItemReq){
        return orderService.createOrderSeata(stockItemReq.getUserId(), stockItemReq.getProductId(), stockItemReq.getStockCount(), new BigDecimal(10),stockItemReq.getError());
    }

    @Operation(summary = " 非全局事务 下单扣减库存 ", description = "非全局事务 下单扣减库存")
    @PostMapping("/create")
    public boolean createOrder(@RequestBody @Valid StockItemReq stockItemReq){
        return orderService.createOrder(stockItemReq.getUserId(), stockItemReq.getProductId(), stockItemReq.getStockCount(), new BigDecimal(10),stockItemReq.getError());
    }

    @PostMapping("/info")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result getUserInfo() {
        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info(JSONObject.toJSONString(authentication.getAuthorities()));
        log.info(JSONObject.toJSONString(authentication.getPrincipal()));
        log.info(JSONObject.toJSONString(authentication.getName()));

        return Result.success(JSONObject.toJSONString(authentication));
    }
}