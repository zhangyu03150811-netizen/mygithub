package com.api.appController.response;

import com.api.appController.response.vo.ProductInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class QueryProductInstallmentResponse {
    @Schema(description = "服务器时间")
    private String serverTime;
    @Schema(description = "产品ID")
    private Integer productId;
    @Schema(description = "产品名")
    private String productName;
//    @Schema(description = "产品名")
//    private String repaymentMethod;
//    private Integer riskDuration;
    private List<ProductInfo> prodetailList;
}
