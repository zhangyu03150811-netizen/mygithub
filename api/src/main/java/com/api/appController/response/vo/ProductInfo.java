package com.api.appController.response.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductInfo {
    @Schema(description = "detailId: perAmount使用")
    private Integer detailId;
    @Schema(description = "每期期限")
    private Integer duration;
    @Schema(description = "服务费率")
    private BigDecimal rate;
    @Schema(description = "总期限-分期用")
    private Integer periodDuration;
    @Schema(description = "最大金额")
    private BigDecimal maxCreditAmount;
    @Schema(description = "最小金额")
    private BigDecimal minCreditAmount;
    @Schema(description = "步长金额")
    private BigDecimal incrAmount;
}
