package com.api.appController.request;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author liupengjie
 * @Date 2022/10/21 18:03
 */
@Data
public class AppSettingInfoRequest {
    @Parameter(name = "配置key", schema = @Schema(description = "配置key", example = "0001"), required = true)
    private String key;
}
