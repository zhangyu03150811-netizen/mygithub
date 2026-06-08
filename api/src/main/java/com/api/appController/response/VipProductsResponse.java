package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class VipProductsResponse {
    @Schema(description = "推荐产品列表, 长度大于0才显示推荐banner图片")
    private List<AppInfo> vipProductList;
    @Schema(description = "banner图片地址")
    private String vipProductImageUrl;
}
