package com.api.appController;

import com.api.appController.request.*;
import com.api.appController.request.common.AppCommonRequset;
import com.api.appController.response.*;
import com.api.controller.vo.RestResponse;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "配置及打点", description = "0")
@RestController
@RequestMapping(value = "/anon")
@Slf4j
public class AppController {


    /**
     * 获取APP图片信息
     * @param request
     * @return
     */
    @Operation(summary = "获取APP图片信息", description = "获取APP图片信息")
    @ApiOperationSupport(order = 1)
    @RequestMapping(value = "/getAppImageList", method = RequestMethod.POST)
    public RestResponse<List<AppImageResponse>> getAppImageList(@ParameterObject AppImageRequest request) {
        return RestResponse.success();
    }

    /**
     * 获取APP信息
     * @param request
     * @return
     */
    @Operation(summary = "获取APP信息", description = "获取APP信息")
    @ApiOperationSupport(order = 2)
    @RequestMapping(value = "/getAppInfo", method = RequestMethod.POST)
    public RestResponse<AppImageResponse> getAppInfo(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    /**
     * 上传操作日志
     * @param request
     * @return
     */
    @Operation(summary = "上传平台打点", description = "公共平台打点，即老平台打点")
    @ApiOperationSupport(order = 3)
    @RequestMapping(value = "/uploadOperation", method = RequestMethod.POST)
    public RestResponse uploadOperation(@ParameterObject OperationRequest request) {
        return RestResponse.success();
    }

    /**
     * 前端上传风控打点
     * @param riskPointRequest
     * @return
     */
    @Operation(summary = "前端上传风控打点", description = "前端上传风控打点")
    @ApiOperationSupport(order = 4)
    @RequestMapping(value = "/uploadRiskPoint", method = RequestMethod.POST)
    public RestResponse uploadRiskPoint(@ParameterObject RiskPointRequest riskPointRequest) {
        return RestResponse.success();
    }

    /**
     * 数据字典
     * @param request
     * @return
     */
    @Operation(summary = "数据字典", description = "数据字典")
    @RequestMapping(value = "/getAppConfig", method = RequestMethod.POST)
    @ApiOperationSupport(order = 5)
    public RestResponse<AppConfigResponse> getAppConfig(@ParameterObject AppConfigInfoRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "数据字典-批量查询", description = "数据字典-批量查询")
    @RequestMapping(value = "/getAppConfigBatch", method = RequestMethod.POST)
    @ApiOperationSupport(order = 6)
    public RestResponse<AppConfigBatchResponse> getAppConfigBatch(@ParameterObject AppConfigInfoBatchRequest request) {
        return RestResponse.success();
    }

    /**
     * 获取地区信息
     * @param request
     * @return
     */
    @Operation(summary = "获取地区信息", description = "获取地区信息")
    @ApiOperationSupport(order = 7)
    @RequestMapping(value = "/region", method = RequestMethod.POST)
    public RestResponse<RegionInfoResponse> region(@ParameterObject RegionInfoRequest request) {
        return RestResponse.success();
    }

    /**
     * 获取app 邮箱 手机号 whatsapp列表
     * @param request
     * @return
     */
    @Operation(summary = "获取客服页面信息", description = "获取app 邮箱 手机号 whatsapp列表")
    @ApiOperationSupport(order = 8)
    @RequestMapping(value = "/getAppValueList", method = RequestMethod.POST)
    public RestResponse<AppValueResponse> getAppValueList(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    /**
     * 获取系统配置
     * @param appConfigInfoRequest
     * @return
     */

    @Operation(summary = "获取系统配置", description = "获取系统配置")
    @ApiOperationSupport(order = 9)
    @RequestMapping(value = "/getAppSetting", method = RequestMethod.POST)
    public RestResponse getAppSetting(@ParameterObject AppSettingInfoRequest appConfigInfoRequest) {
        return RestResponse.success();
    }

}
