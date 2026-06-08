package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RebrrowFlagResponse {
    @Schema(description = "\"1\"为复贷")
    private String reborrowFlag;
}
