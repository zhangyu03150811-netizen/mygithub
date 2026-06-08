package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CopyCustInfoRequest extends AppCommonRequset {
    @Parameter(name = "appssid", schema = @Schema(description = "子产品对应的appSsid", example = "000101"))
    private String appssid;
    @Parameter(name = "ogAppssid", schema = @Schema(description = "当前主产品号", example = "0001"))
    private String ogAppssid;
}
