package com.skywalk.zktx.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "seata-stock-service")
public interface StockFeignClient {
    
    @PostMapping("/stock/deduct")
    Boolean deductStock(@RequestParam Long productId, @RequestParam Integer count);
}