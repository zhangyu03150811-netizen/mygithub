package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class PayInfoRequest extends AppCommonRequset {
    @Parameter(name = "payType", schema = @Schema(description = "类型通常与还款详情相对应 00-正常还款 01-展期还款 03-分期还款 0304-分期展期还款", example = "00"), required = true)
    private String payType;
    @Schema(description = "订单编号，首页返回")
    @Parameter(name = "orderId", schema = @Schema(description = "订单编号，首页返回", example = "12123"), required = true)
    private Long orderId;
    @Parameter(name = "payChannel", schema = @Schema(description = "支付渠道，查询支付列表接口返回", example = "oxxo"), required = true)
    @Schema(description = "支付渠道，查询支付列表接口返回")
    private String payChannel;// 支付渠道
    /**
     * 分期使用
     */
    @Schema(description = "分期包必传的字段，单期不用，用户选择还款的还款计划id多个用逗号（,）分割，只能连续还，不能跳着还款，前端需做控制", example = "123,124")
    private String repayPlanIdList;

    //uganda
    private String payChannelName;
    private String bankAccountNumber;
}
