package com.skywalk.zktx.controller;

import com.skywalk.zktx.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "库存", description = "库存")
@RestController
@RequestMapping("/stock")
public class StockController {
    
    private final StockService stockService;
    
    public StockController(StockService stockService) {
        this.stockService = stockService;
    }
    
    @PostMapping("/deduct")
    public boolean deductStock(@RequestParam Long productId, @RequestParam Integer count) {
        boolean deductStock = stockService.deductStock(productId, count);
        return deductStock;
    }

    @Operation(summary = "初始化100个产品库存 ", description = "初始化100个产品库存")
    @PostMapping("/init")
    public Boolean init() {
        stockService.init();
        return true;
    }
}