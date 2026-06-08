package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginResponse {
    @Schema(description = "登陆token")
    private String token;
    @Schema(description = "用户编号")
    private String userId;
    @Schema(description = "是否为测试用户 1-测试用户")
    private String testCustFlag;
    @Schema(description = "是否为首次登陆 1-是")
    private String newCustFlag;

}
