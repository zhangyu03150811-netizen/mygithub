package com.api.appController.request;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginRequest {
    @Parameter(name = "appssid", schema = @Schema(description = "盘号", example = "0001"), required = true)
    private String appssid;
    @Parameter(name = "language", schema = @Schema(description = "语言", example = "es"), required = true)
    private String language;
    @Schema(description = "手机号", required = true)
    private String phoneNo;
    @Schema(description = "验证码", example = "1234",required = true)
    private String smsCode;
    @Schema(description = "谷歌id", required = true)
    private String gaid;
    private String appInstanceId;
}
