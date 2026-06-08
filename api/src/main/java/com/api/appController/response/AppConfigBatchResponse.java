package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class AppConfigBatchResponse {
    @Schema(description = "数据字典-key|key/values")
    private List<AppConfigResponse> key;
}
