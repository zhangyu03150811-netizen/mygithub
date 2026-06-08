package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RegionInfoResponse {
    //地区主键编号
    @Schema(description = "地区id")
    private Integer regionId;
    //地区名称
    @Schema(description = "地区名称")
    private String regionName;
    //地区父id
    @Schema(description = "地区父级id")
    private Integer regionParentId;
    //地区级别 1-省 2-州 3-区域
    @Schema(description = "地区级别 1-省 2-州 3-区域")
    private Integer regionLevel;
    //邮编
    @Schema(description = "邮编")
    private String zipCode;
}
