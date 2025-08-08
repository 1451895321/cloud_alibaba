package com.skywalk.zktx.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDTO {
    
    private Long userId;
    
    private BigDecimal totalAmount;
    
    private List<OrderItemDTO> items;
}