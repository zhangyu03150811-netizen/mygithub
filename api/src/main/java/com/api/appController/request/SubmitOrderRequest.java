package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SubmitOrderRequest extends AppCommonRequset {
    @Parameter(name = "orderId", schema = @Schema(description = "订单ID，preSubmitOrder返回", example = "1"), required = true)
    private Long orderId;
    @Schema(description = "订单编号")
    @Parameter(name = "orderNo", schema = @Schema(description = "订单编号， preSubmitOrder返回", example = "12456789012345678"))
    private String orderNo;
    @Schema(description = "位置信息: 纬度+\",\"+经度")
    private String lbs;

    @Schema(description = "银行卡编号")
    private String bankCardId;
}
