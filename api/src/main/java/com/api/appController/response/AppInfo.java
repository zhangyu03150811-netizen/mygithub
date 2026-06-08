package com.api.appController.response;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AppInfo {
    @Schema(description = "app跳转地址")
    private String logoUrl;
    @Schema(description = "应用名称")
    private String appName;
    @Schema(description = "应用logo地址")
    private String downUrl;
}
