package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CopyCustInfoResponse {
    @Schema(description = "子产品userId")
    private Long newUserId;
    @Schema(description = "\"1\" 为首次注册成功")
    private String newCustFlag;
}
