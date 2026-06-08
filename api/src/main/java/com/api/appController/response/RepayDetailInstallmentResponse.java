package com.api.appController.response;

import com.api.appController.response.vo.RepayDetailInstallment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class RepayDetailInstallmentResponse {
    @Schema(description = "订单编号")
    private String orderNo;
    @Schema(description = "结清状态 0-未结清 ,1-已结清 ,4-展期结清 ,5-逾期展期结清")
    private Integer settleStatus;
    @Schema(description = "分期期数")
    private Integer totalPeriod;
    @Schema(description = "还款计划")
    private List<RepayDetailInstallment> resultMapPlanList;
}
