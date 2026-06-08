package com.api.appController.request.common;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * appssid	[string]	是	当前产品号（子产品传appSsid）
 * userId	[int]	否	登录时成功时获取（子产品传curUserId）---必传
 * lbs	[string]	是	经纬度，无法定位时传0,0
 * language	[string]	是	语言，默认传es
 * versionName	[string]	是	版本名称
 * versionCode	[string]	是	版本号
 * deviceId	[string]	是	设备ID, deviceId与imei保持一致
 * imei	[string]	是	设备识别码, deviceId与imei保持一致
 * ip	[string]	是	当前手机ip地址
 * channel	[string]	是	频道，默认传googleplay
 * systemMode	[string]	是	设备型号
 * googleMobileNo	[string]	否	登录手机号
 * googleGaid	[string]	是	谷歌广告id
 * googleUserAgent	[string]	是	用户代理
 */
@Data
public class AppCommonRequset {
    @Parameter(name = "appssid", schema = @Schema(description = "当前盘号（子产品传appSsid）", example = "0001"), required = true)
    private String appssid;
    @Parameter(name = "userId", schema = @Schema(description = "登录时成功时获取（子产品传curUserId）---必传", example = "1"))
    private Long userId;
    @Parameter(name = "language", schema = @Schema(description = "语言", example = "es"), required = true)
    private String language;
    @Parameter(name = "versionCode", schema = @Schema(description = "版本号", example = "1.0.0"), required = true)
    private String versionCode;
    @Parameter(name = "versionName", schema = @Schema(description = "版本名", example = "100"), required = true)
    private String versionName;

    @Parameter(name = "gaid", schema = @Schema(description = "谷歌广告id", example = "00000000-0000-0000-0000-000000000000"), required = true)
    private String gaid;
    @Parameter(name = "googleUserAgent", schema = @Schema(description = "用户代理"))
    private String googleUserAgent;
    @Parameter(name = "googleGaid", schema = @Schema(description = "谷歌广告id", example = "00000000-0000-0000-0000-000000000000"), required = true)
    private String googleGaid;
    @Parameter(name = "googleMobileNo", schema = @Schema(description = "登录手机号"))
    private String googleMobileNo;

    @Parameter(name = "deviceId", schema = @Schema(description = "设备ID, deviceId与imei保持一致"))
    private String deviceId;
    @Parameter(name = "imei", schema = @Schema(description = "设备识别码, deviceId与imei保持一致"))
    private String imei;
    @Parameter(name = "channel", schema = @Schema(description = "频道，默认传googleplay", example = "googleplay"))
    private String channel;
    @Parameter(name = "ip", schema = @Schema(description = "当前手机ip地址", example = "127.0.0.1"))
    private String ip;
    @Parameter(name = "systemMode", schema = @Schema(description = "设备型号"))
    private String systemMode;
}
