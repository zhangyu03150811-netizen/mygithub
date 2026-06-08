package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author liupengjie
 * @Date 2022/10/21 18:03
 */
@Data
public class AppConfigInfoRequest {
    @Schema(description = "数据字典key")
    private String type;
}
