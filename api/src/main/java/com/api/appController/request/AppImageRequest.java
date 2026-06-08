package com.api.appController.request;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AppImageRequest {
    @Parameter(name = "appssid", schema = @Schema(description = "盘号", example = "0001"), required = true)
    private String appssid;
    @Schema(description = "图片类型 （03 - banner ）", example = "03", required = true)
    private String imageType;

}
