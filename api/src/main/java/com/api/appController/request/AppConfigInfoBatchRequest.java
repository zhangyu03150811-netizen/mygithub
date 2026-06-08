package com.api.appController.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author liupengjie
 * @Date 2022/10/21 18:03
 */
@Data
public class AppConfigInfoBatchRequest {
    @Schema(description = "数据字典key， 多key时使用逗号分开，例：sex,bankCardNameList")
    private String type;
}
