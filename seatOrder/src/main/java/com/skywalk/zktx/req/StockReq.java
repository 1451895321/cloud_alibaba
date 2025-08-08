package com.skywalk.zktx.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author:lwf
 * @description：信息发布控制类
 * @company:Skywalk
 * @version:1.0
 * @date:2025/6/13 14:03
 */
@Data
@Schema(description = "提交库存明细")
public class StockReq implements Serializable {

    @Valid  // 嵌套校验订单列表
    @NotEmpty(message = "提交库存明细详情不能为空")
    @Schema(description = "提交库存明细详情",requiredMode = Schema.RequiredMode.REQUIRED)
    private List<StockItemReq> stockItemReqs;
}
