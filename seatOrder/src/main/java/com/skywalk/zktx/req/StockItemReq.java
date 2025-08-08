package com.skywalk.zktx.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author:lwf
 * @description：信息发布控制类
 * @company:Skywalk
 * @version:1.0
 * @date:2025/6/13 14:03
 */
@Data
@Schema(description = "提交盘点明细")
public class StockItemReq implements Serializable {

    @NotNull(message = "userId不能为空")
    @Schema(description = "userId",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long userId;

    @NotNull(message = "productId不能为空")
    @Schema(description = "productId",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @NotNull(message = "数量不能为空")
    @Schema(description = "数量",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stockCount;

    @NotNull(message = "模拟订单是否出现异常")
    @Schema(description = "模拟订单是否出现异常",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer error;
}
