package com.api.appController.response.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class RepayDetailInstallment {
    @Schema(description = "还款计划id")
    private Integer repayPlanId;
    @Schema(description = "结清状态 0-未结清 ,1-提前结清 ,3-逾期结清 ,4-展期结清 ,5-逾期展期结清 ,6-异常结清 ,2-正常结清")
    private Integer settleStatus;
    @Schema(description = "延长天数")
    private Integer extendDuration;
    @Schema(description = "还款金额")
    private BigDecimal repayAmount;
    @Schema(description = "展期还款金额")
    private BigDecimal afterExtendOrderAmt;
    @Schema(description = "利息")
    private BigDecimal interest;
    @Schema(description = "滞纳金")
    private BigDecimal lateFee;
    @Schema(description = "抵扣金额")
    private BigDecimal deductionFee;
    @Schema(description = "税费")
    private BigDecimal iva;
    @Schema(description = "还款金额")
    private BigDecimal totalRepay;
    @Schema(description = "展期时间")
    private String extendDate;
    @Schema(description = "还款时间")
    private String repayDate;
    @Schema(description = "逾期天数")
    private Integer overDueDays;
    @Schema(description = "当前期数")
    private Integer curDuration;
    @Schema(description = "是否默认选中 1-选中")
    private Integer selectMark;
    private BigDecimal loanAmount;
    @Schema(description = "其他费用")
    private BigDecimal otherFee;


    private String title;
    private Map<String, String> redTitleMap;
    private String title2;
    private Map<String, String> redTitle2Map;
    private String title3;
    private Map<String, String> redTitle3Map;
}
