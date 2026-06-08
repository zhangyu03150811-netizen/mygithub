package com.api.appController.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RegionInfoRequest {
    @Schema(description = "获取省默认值传-1, 获取市传省返回的regionId, 获取区传市返回的regionId")
    private Integer regionParentId;
    @Schema(description = "获取省默认值传1, 获取市默认值传2, 获取区默认值传3")
    private Integer regionlevel;
}
