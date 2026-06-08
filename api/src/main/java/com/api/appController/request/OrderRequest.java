package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest extends AppCommonRequset {
    @Parameter(name = "productId", schema = @Schema(description = "产品id", example = "1"), required = true)
    private Integer productId;
    @Parameter(name = "detailId", schema = @Schema(description = "产品详情id", example = "1001"), required = true)
    private Integer detailId;
    @Parameter(name = "applyAmount", schema = @Schema(description = "申请金额，金额选择页选择", example = "1000"), required = true)
    private BigDecimal applyAmount;
    @Schema(description = "位置信息: 纬度+\",\"+经度", required = true)
    private String lbs;
}
