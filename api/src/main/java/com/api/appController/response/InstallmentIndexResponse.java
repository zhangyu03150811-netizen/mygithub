package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class InstallmentIndexResponse {
    @Schema(description = "是否支持展期支付, 1:支持")
    private String extendFlag;
    @Schema(description = "真分期-1")
    private Integer orderType;
    @Schema(description = "订单状态 （-1是默认首页  0 还款中 1 逾期中  3申请拒绝 2未放款）")
    private Integer overdueStatus;
    @Schema(description = "首页显示申请金额")
    private BigDecimal creditAmount;
    @Schema(description = "日滞纳金")
    private BigDecimal dayLateFee;
    @Schema(description = "还款日期")
    private String repaymentDate;
    @Schema(description = "展期时间")
    private Integer extendDuration;
    @Schema(description = "申请日期")
    private String submitTime;
    @Schema(description = "申请金额")
    private BigDecimal applyAmt;
    @Schema(description = "申请金额")
    private BigDecimal applyAmount;
    @Schema(description = "订单ID")
    private Long orderId;
    @Schema(description = "订单编号")
    private String orderNo;
    @Schema(description = "放款状态")
    private Integer loanStatus;
    @Schema(description = "审批状态")
    private Integer approveStatus;
    @Schema(description = "复贷标识", example = "1: 复贷.")
    private String reborrowFlag;
    @Schema(description = "支付token")
    private String payToken;
    @Schema(description = "拒绝状态中的天数")
    private Integer reapplicationDays;
    @Schema(description = "拒绝状态中可申请时间")
    private String reapplicationDate;
}
