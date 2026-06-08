package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderListForMulAppResponse {
    @Schema(description = "app名称")
    private String appName;
    @Schema(description = "订单ID")
    private Long orderId;
    @Schema(description = "app logo地址")
    private String logoUrl;
    @Schema(description = "当前产品 产品号")
    private String appSsid;
    @Schema(description = "申请借款金额")
    private String applyAmount;
    @Schema(description = "延长期限")
    private String extendDuration;
    @Schema(description = "当前产品 userId")
    private String curUserId;
    @Schema(description = "申请借款时间")
    private String submitTime;
    @Schema(description = "还款日期")
    private String repayDate;
    @Schema(description = "订单状态: 0-审核中, 1-拒绝, 2-订单完成, 3-逾期, 4-还款中, 5-放款失败,6-放款处理中")
    private String viewStatus;

    @Schema(description = "还款金额")
    private String repayAmt;
    @Schema(description = "逾期天数")
    private Integer overdueDays;
    @Schema(description = "是否支持展期支付, 1:支持.")
    private String extendFlag;
}
