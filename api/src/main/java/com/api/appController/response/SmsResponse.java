package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SmsResponse {
    @Schema(description = "验证码")
    private String smsCode;
}
