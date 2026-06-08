package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RepayDetailRequest extends AppCommonRequset {
    @Parameter(name = "payType", schema = @Schema(description = "还款类型 00-正常还款（单期包用） 01-展期还款（单期包用） 03-分期还款（分期包用） 0304-分期展期还款（分期包用）", example = "00"), required = true)
    private String payType;
    @Parameter(name = "orderId", schema = @Schema(description = "订单ID，首页接口返回", example = "1"), required = true)
    private Long orderId;
}
