package com.api.appController.response;

import com.api.appController.response.vo.RepayDetailInstallment;
import com.api.appController.response.vo.RepayDetailPreInstallment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * preAmount	[string]	是	还款金额, Repayment amount, Monto de devolución
 * disbursalAmount	[string]	是	到账金额, Amount to receive, Cantidad a recibir
 * serviceFee	[string]	是	服务费, Sevice commission, Comisión de servicio
 * iva	[string]	是	增值税, IVA, IVA
 * intAmount	[string]	是	利息, Interest, Interés
 * processingFee	[string]	是	增值税, Processing Fee---加纳
 * ext	[array]	否	扩展字段
 * ext.name	[string]	否	名称文案
 * ext.amount	[string]	否	金额
 * couponEndDate	[string]	否	优惠券到期日
 * paymentDate	[string]	否	放款日期
 * repayDate	[string]	否	还款日期
 * couponBannerDesc	[array]	否	描述
 * couponRateDesc	[object]	否	需要替换的字段MAP
 * afterCouponRepayAmount	[object]	否	券后金额
 */
@Data
public class PreAmountResponse {
    @Schema(description = "到账金额")
    private BigDecimal disbursalAmount;
    @Schema(description = "还款金额")
    private BigDecimal preAmount;
    @Schema(description = "服务费")
    private BigDecimal serviceFee;
    @Schema(description = "增值税")
    private BigDecimal iva;
    @Schema(description = "利息")
    private BigDecimal intAmount;
    /** 分期字段  **/
    @Schema(description = "总期数")
    private Integer totalPeriod;
    @Schema(description = "其他金额")
    private BigDecimal totalOtherFee;
    @Schema(description = "每期期限")
    private Integer duration;
    @Schema(description = "还款时间")
    private String repayDate;
    @Schema(description = "申请金额")
    private BigDecimal serverApplyAmount;
    @Schema(description = "服务费率")
    private BigDecimal serviceFeeRate;
    private String apr;

    @Schema(description = "还款计划")
    private List<RepayDetailPreInstallment> resultMapPlanList;

}
