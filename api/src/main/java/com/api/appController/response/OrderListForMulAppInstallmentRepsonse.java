package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderListForMulAppInstallmentRepsonse {
    @Schema(description = "app名称")
    private String appName;
    @Schema(description = "盘号")
    private String appSsid;
    @Schema(description = "app logo")
    private String logoUrl;
    @Schema(description = "订单ID")
    private Long orderId;
    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "延长期限-----用于展期按钮时间显示")
    private Integer extendDuration;
    @Schema(description = "申请借款金额")
    private BigDecimal applyAmount;
    @Schema(description = "当前产品 userId")
    private Long curUserId;
    @Schema(description = "申请借款时间")
    private String submitTime;
    @Schema(description = "逾期天数-----用于逾期状态时间显示")
    private Integer overdueDays;
    @Schema(description = "分期期数")
    private Integer totalPeriod;
    @Schema(description = "是否支持展期支付, 1:支持")
    private String extendFlag;
    @Schema(description = "还款日期")
    private String repayDate;
    @Schema(description = "notSettleCount")
    private Integer notSettleCount;
    @Schema(description = "拒绝状态中可申请时间")
    private String reapplicationDate;
    @Schema(description = "0 审核中 1 拒绝 2 再次申请 3 逾期 4 还款中 5放款失败 6 通过、放款中")
    private String viewStatus;
}
