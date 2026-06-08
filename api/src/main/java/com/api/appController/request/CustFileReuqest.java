package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CustFileReuqest extends AppCommonRequset {
    @Schema(description = "图片链接地址 多个用,分割")
    private String imageUrls;
    @Schema(description = "类型")
    private String type;
}
