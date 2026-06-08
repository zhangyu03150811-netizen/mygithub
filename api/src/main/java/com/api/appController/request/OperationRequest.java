package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OperationRequest extends AppCommonRequset {
    @Schema(description = "事件名称")
    private String optType;
    @Schema(description = "位置信息: 纬度+\",\"+经度")
    private String gpsInfo;
    @Schema(description = "位置信息: 纬度+\",\"+经度")
    private String lbs;
    @Schema(description = "产品/硬件的制造商")
    private String equipmentBrand;
    @Schema(description = "手机型号")
    private String equipmentType;
    @Schema(description = "设备id")
    private String imei;
    @Schema(description = "版本名称")
    private String versionName;
    @Schema(description = "版本号")
    private String versionCode;
    @Schema(description = "谷歌广告ID")
    private String gaid;
    @Schema(description = "uuid")
    private String uuid;
    @Schema(description = "手机操作系统版本")
    private String os_version;
    @Schema(description = "用户代理")
    private String user_agent;
    @Schema(description = "手机语言")
    private String mobile_language;
//    @Schema(description = "用户代理")
//    private String data;
}
