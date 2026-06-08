package com.api.appController.response.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class RepayDetailPreInstallment {
    @Schema(description = "还款金额")
    private BigDecimal repayAmount;
    @Schema(description = "利息")
    private BigDecimal interest;
    @Schema(description = "税费")
    private BigDecimal iva;
    @Schema(description = "还款时间")
    private String repayDate;
    @Schema(description = "当前期数")
    private Integer curDuration;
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
