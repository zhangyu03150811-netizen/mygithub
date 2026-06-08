package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class IndexForMulAppResp {

    @Schema(description = "盘号")
    private String appSsid;
    @Schema(description = "app name")
    private String appName;
    @Schema(description = "app logo")
    private String logoUrl;
    @Schema(description = "当前盘的userId，进入子产品后用此值")
    private String curUserId;
    @Schema(description = "viewStatus : 0-可申请  1-已放款未结清 2-已逾期 3-审批中 4-拒绝 5-放款失败 6-放款中")
    private String viewStatus;

    @Schema(description = "展期标识 1为可展期")
    private String extendFlag;
    @Schema(description = "展期期数")
    private String extendDuration;
    @Schema(description = "复借标识 1-复借")
    private String reborrowFlag;

    @Schema(description = "订单id")
    private Long orderId;
    @Schema(description = "当前最大可申请金额")
    private BigDecimal maxCreditAmount;
}
