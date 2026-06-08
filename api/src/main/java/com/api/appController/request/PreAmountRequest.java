package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/*
productId	[string]	是	商品ID
detailId	[string]	是	详情ID
applyAmount	[string]	是	选择申请的金额
 */
@Data
public class PreAmountRequest extends AppCommonRequset {
    @Schema(description = "产品ID", defaultValue = "")
    private Integer productId;
    @Schema(description = "详情ID")
    private Integer detailId;
    @Schema(description = "选择申请的金额")
    private BigDecimal applyAmount;
}
