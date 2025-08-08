package com.skywalk.zktx.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "stock-service", path = "/stock")
public interface StockFeignClient {
    
    @PostMapping("/deduct")
    Boolean deduct(@RequestParam Long productId, @RequestParam Integer quantity);
}