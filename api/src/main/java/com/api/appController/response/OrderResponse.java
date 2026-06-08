package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderResponse {
    @Schema(description = "订单ID")
    private Long orderId;
    @Schema(description = "订单编号")
    private String orderNo;
    @Schema(description = "手机号")
    private String mobile;
    @Schema(description = "订单状态")
    private String orderStatus;
}
