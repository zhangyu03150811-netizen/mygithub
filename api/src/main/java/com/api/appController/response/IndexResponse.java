package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class IndexResponse {
    @Schema(description = "复贷标识", example = "1: 复贷.")
    private String reborrowFlag;
    @Schema(description = "信用卡下单（传1）-墨西哥", example = "1")
    private String submitOrderType;
    @Schema(description = "拒绝状态中的天数")
    private Integer reapplicationDays;
    @Schema(description = "拒绝状态中可申请时间")
    private String reapplicationDate;
    @Schema(description = "默认分期0、真分期1")
    private Integer orderType;
    @Schema(description = "订单ID")
    private Long orderId;
    @Schema(description = "订单编号")
    private String orderNo;
    @Schema(description = "申请金额")
    private BigDecimal applyAmount;
    @Schema(description = "申请金额")
    private BigDecimal applyAmt;
    @Schema(description = "首页显示申请金额")
    private BigDecimal creditAmount;
    @Schema(description = "利息")
    private BigDecimal intAmount;
    @Schema(description = "日滞纳金")
    private BigDecimal dayLateFee;
    @Schema(description = "期限")
    private Integer duration;
    @Schema(description = "展期时间")
    private Integer extendDuration;
    @Schema(description = "订单状态（-1 -可申请 0-已放款 1-逾期 3-拒绝 2-审核中 放款中 放款失败）")
    private Integer overdueStatus;
    @Schema(description = "放款状态")
    private Integer loanStatus;
    @Schema(description = "审批状态")
    private Integer approveStatus;
    @Schema(description = "审批状态 描述")
    private String approvalStatusDesc;
    @Schema(description = "还款金额")
    private BigDecimal repayAmt;
    @Schema(description = "服务费")
    private BigDecimal serviceFee;
    @Schema(description = "税费")
    private BigDecimal iva;
    @Schema(description = "申请日期")
    private String applyDate;
    @Schema(description = "申请日期")
    private String submitTime;
    @Schema(description = "逾期天数")
    private Integer overdueDays;
    @Schema(description = "还款日期")
    private String repaymentDate;
    @Schema(description = "滞纳金")
    private BigDecimal lateFee;
    @Schema(description = "抵扣金额")
    private BigDecimal deductionFee;
    @Schema(description = "手续费")
    private BigDecimal mprepayFee;
    @Schema(description = "是否支持展期支付, 1:支持")
    private String extendFlag;

}
