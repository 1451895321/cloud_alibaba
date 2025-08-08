package com.skywalk.zktx.controller;

import com.alibaba.nacos.api.model.v2.Result;
import com.skywalk.zktx.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stock")
@RequiredArgsConstructor
public class StockController {
    
    private final StockService stockService;
    
    @PostMapping("/deduct")
    public Boolean deduct(@RequestParam Long productId, @RequestParam Integer quantity) {
        boolean success = stockService.deduct(productId, quantity);
        return success;
    }



    @PostMapping("/init")
    public Boolean init() {
        stockService.init();
        return true;
    }
}