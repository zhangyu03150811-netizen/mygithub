package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AppConfigResponse {
    @Schema(description = "数据字典-key")
    private String code;
    @Schema(description = "数据字典-value")
    private String value;
}
