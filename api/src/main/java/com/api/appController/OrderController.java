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

@Tag(name = "订单相关", description = "4")
@RestController
@RequestMapping(value = "/")
@Slf4j
public class OrderController {
    @Operation(summary = "预下单接口", description = "预下单接口")
    @ApiOperationSupport(order = 1)
    @RequestMapping(value = "order/preSubmitOrder", method = RequestMethod.POST)
    public RestResponse<OrderResponse> preSubmitOrder(@ParameterObject OrderRequest  request) {
        return RestResponse.success();
    }
    @Operation(summary = "确认提交订单界面接口", description = "确认提交订单界面接口")
    @ApiOperationSupport(order = 2)
    @RequestMapping(value = "order/submitOrder", method = RequestMethod.POST)
    public RestResponse<SubmitOrderResponse> submitOrderV2(@ParameterObject SubmitOrderRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "订单列表", description = "订单列表")
    @ApiOperationSupport(order = 3)
    @RequestMapping(value = "mul/orderListForMulApp", method = RequestMethod.POST)
    public RestResponse<List<OrderListForMulAppResponse>> orderListForMulApp(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    @Operation(summary = "分期-订单列表", description = "分期-订单列表")
    @ApiOperationSupport(order = 4)
    @RequestMapping(value = "installment/orderListForMulAppInstallment", method = RequestMethod.POST)
    public RestResponse<OrderListForMulAppInstallmentRepsonse> orderListForMulAppInstallment(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    @Operation(summary = "查询还款详情", description = "查询还款详情，与首页接口配合使用 (anon/index)" +
            ", 部分字段可取首页接口字段，展期需根据首页extendFlag字段判断是否允许展期，不允许展期前端不应展示入口")
    @ApiOperationSupport(order = 5)
    @RequestMapping(value = "order/repayDetail", method = RequestMethod.POST)
    public RestResponse<RepayDetailResponse> repayDetail(@ParameterObject RepayDetailRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "分期-还款详情", description = "分期-还款详情，与首页接口配合使用 (anon/appIndexInstallment)" +
            ", 部分字段可取首页接口字段，展期需根据首页extendFlag字段判断是否允许展期，不允许展期前端不应展示入口")
    @ApiOperationSupport(order = 6)
    @RequestMapping(value = "installment/repayDetailInstallment", method = RequestMethod.POST)
    public RestResponse<RepayDetailInstallmentResponse> repayDetailInstallment(@ParameterObject RepayDetailRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "查询支付列表", description = "查询支付列表")
    @ApiOperationSupport(order = 7)
    @RequestMapping(value = "pay/getPayChannelList", method = RequestMethod.POST)
    public RestResponse<List<PayChannelListResponse>> getPayChannelList(@ParameterObject PayChannelListRequest commonRequset) {
        return RestResponse.success();
    }

    @Operation(summary = "获取支付链接", description = "获取支付链接")
    @ApiOperationSupport(order = 8)
    @RequestMapping(value = "pay/getPayInfo", method = RequestMethod.POST)
    public RestResponse<PayInfoResponse> payList(@ParameterObject PayInfoRequest paymentRequest) {
        return RestResponse.success();
    }

    @Operation(summary = "分期-获取支付链接", description = "分期-获取支付链接")
    @ApiOperationSupport(order = 9)
    @RequestMapping(value = "installment/getPayInfoInstallment", method = RequestMethod.POST)
    public RestResponse<GetPayInfoInstallmentResponse> getPayInfoInstallment(@ParameterObject PayInfoRequest paymentRequest) {
        return RestResponse.success();
    }

//    @Operation(summary = "检查订单是否为分期", description = "检查订单是否为分期")
//    @RequestMapping(value = "installment/getOrderType", method = RequestMethod.POST)
//    public RestResponse getOrderType(AppCommonRequset request){
//        return RestResponse.success();
//    }





}
