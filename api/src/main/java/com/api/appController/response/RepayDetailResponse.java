package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RepayDetailResponse {
    @Schema(description = "服务费")
    private BigDecimal serviceFee;
    @Schema(description = "税费")
    private BigDecimal iva;
    @Schema(description = "应还款金额")
    private BigDecimal repayAmt;
    @Schema(description = "展期金额")
    private BigDecimal afterExtendOrderAmt;
    @Schema(description = "逾期天数")
    private Integer overDueDays;
    @Schema(description = "申请金额/本金")
    private BigDecimal loanAmount;
    @Schema(description = "逾期费")
    private BigDecimal lateFee;
    @Schema(description = "利息")
    private BigDecimal interest;
    @Schema(description = "抵扣金额")
    private BigDecimal deductionFee;
    private BigDecimal mpFee;
    @Schema(description = "展期 延长天数")
    private Integer extendDuration;
    @Schema(description = "展期 延长后到期日")
    private String extendDate;
}
