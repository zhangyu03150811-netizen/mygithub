package com.api.appController;

import com.api.appController.request.*;
import com.api.appController.request.common.AppCommonRequset;
import com.api.appController.response.*;
import com.api.controller.vo.RestResponse;
import com.api.controller.vo.jsonbean.JsonData;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "进件页相关", description = "2")
@RestController
@RequestMapping(value = "/")
@Slf4j
public class CustomerController {
    /**
     * 查询是否复贷
     * @param userId
     * @return
     */
    @Operation(summary = "查询是否复贷", description = "查询是否复贷")
    @ApiOperationSupport(order = 1)
    @RequestMapping(value = "cust/getReborrowFlag", method = RequestMethod.POST)
    public RestResponse<RebrrowFlagResponse> getReborrowFlag(@RequestParam("userId") Long userId) {
        return RestResponse.success();
    }
    /**
     * 首页接口
     * @Subject CUserInfo cUserInfo
     * @param request
     * @return
     */
    @Operation(summary = "首页接口", description = "overdueStatus -1-是默认首页  0-还款中 1-逾期中     2-（判断loanStatus 2 放款失败  approveStatus 4 &&  loanStatus ==3 放款中  else 审核中） 3-申请拒绝")
    @ApiOperationSupport(order = 2)
    @RequestMapping(value = "anon/index", method = RequestMethod.POST)
    public RestResponse<IndexResponse> index(@ParameterObject IndexRequest request) {
        return RestResponse.success();
    }
    /**
     * 首页接口-分期
     * @Subject CUserInfo cUserInfo
     * @param request
     * @return
     */
    @Operation(summary = "首页接口-分期", description = "首页-分期")
    @ApiOperationSupport(order = 3)
    @RequestMapping(value = "anon/appIndexInstallment", method = RequestMethod.POST)
    public RestResponse<InstallmentIndexResponse> appIndexInstallment(@ParameterObject IndexRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "多产品列表", description = "子产品流程\n" +
            "header 中 mulFlag = 1\n" +
            "先调用/mul/v3/indexForMulApp 获取子产品列表\n" +
            "\n" +
            "如果子产品curUserId为空时, 调用此接口\n" +
            "mul/copyCustInfo 此接口会返回 子产品userId\n" +
            "\n" +
            "进入子产品流程后 除token外  userId appssid header里的client-id currentUserId 需换成子产品信息")
    @ApiOperationSupport(order = 4)
    @RequestMapping(value = "/mul/v3/indexForMulApp", method = RequestMethod.POST)
    public RestResponse<List<IndexForMulAppResp>> indexForMulApp(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    /**
     * 多产品首页-分期
     * @Subject CUserInfo cUserInfo
     * @param request
     * @return
     */
    @Operation(summary = "分期-多贷首页", description = "分期-多贷首页, 流程同单期")
    @ApiOperationSupport(order = 5)
    @RequestMapping(value = "installment/indexForMulAppInstallment", method = RequestMethod.POST)
    public RestResponse<List<IndexForMulAppResp>> indexForMulAppInstallment(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    @Operation(summary = "子产品copy信息", description = "子产品curUserId为空时, 调用此接口.")
    @ApiOperationSupport(order = 6)
    @RequestMapping(value = "mul/copyCustInfo", method = RequestMethod.POST)
    public RestResponse<CopyCustInfoResponse> copyCustInfo(@ParameterObject CopyCustInfoRequest request) {
        return RestResponse.success();
    }


    /**
     * 保存用户信息
     * @param customerReq
     * @return
     */
    @Operation(summary = "保存用户信息", description = "保存用户信息")
    @ApiOperationSupport(order = 7)
    @RequestMapping(value = "cust/saveBasicCustInfo", method = RequestMethod.POST)
    public RestResponse saveBasicCustInfo(@ParameterObject CustomerRequest customerReq) {
        return RestResponse.success();
    }

    /**
     * 用户信息查询
     * @param customerReq
     * @return
     */
    @Operation(summary = "用户信息查询", description = "用户信息查询")
    @ApiOperationSupport(order = 8)
    @RequestMapping(value = "cust/custInfoBasicQuery", method = RequestMethod.POST)
    public RestResponse<CustInfoBasicQueryResponse> custInfoBasicQuery(@RequestParam(value = "pageType", required = false) Integer pageType, @ParameterObject AppCommonRequset customerReq) {
        return RestResponse.success();
    }

    /**
     * 保存联系人信息
     * @param linkmanRequest
     * @return
     */
    @Operation(summary = "保存联系人信息", description = "保存联系人信息")
    @ApiOperationSupport(order = 9)
    @RequestMapping(value = "cust/saveLinkman", method = RequestMethod.POST)
    public RestResponse saveLinkman(@ParameterObject LinkmanRequest linkmanRequest) {
        return RestResponse.success();
    }

    /**
     * 联系人信息查询
     * @param linkmanRequest
     * @return
     */
    @Operation(summary = "联系人信息查询", description = "联系人信息查询")
    @ApiOperationSupport(order = 10)
    @RequestMapping(value = "cust/linkmanQuery", method = RequestMethod.POST)
    public RestResponse<LinkmanResponse> linkmanQuery(@ParameterObject LinkmanQueryRequest linkmanRequest) {
        return RestResponse.success();
    }

    @Operation(summary = "上传json数据", description =
            "            Map<String, String> mapParam = new HashMap<>();\n" +
                    "            mapParam.putAll(commMap());\n" +
                    "            Map<String, String> header = commMap();\n" +
                    "            Map<String, File> fileMap = new HashMap<>();\n" +
                    "            String textByPath = FileUtils.getTextByPath(\"/json/gzip.txt\");\n" +
                    "            textByPath = GzipUtil.compress(textByPath);\n" +
                    "            textByPath = AESUtil.encrypt(textByPath, \"f202bf59be45b7eb262ac07851351468\");\n" +
                    "            LogUtils.logJson(textByPath);\n" +
                    "\n" +
                    "            String respStr = OkHttpUtils.postJson(host + mPathMap.get(\"/feature/msgFeatureV3\"), textByPath, header);\n" +
                    "            JSONObject jsonObject = JSON.parseObject(respStr);\n" +
                    "            String code = jsonObject.getString(mFieldMap.get(\"code\"));")
    @ApiOperationSupport(order = 11)
    @RequestMapping(value = "feature/msgFeatureV3", method = RequestMethod.POST)
    public RestResponse msgFeatureV3(@RequestBody JsonData jsonData) {
        return RestResponse.success();
    }

    /**
     * 上传证件照片
     * @param request
     * @param frontImage
     * @return
     */
    @Operation(summary = "上传证件照片", description = "上传证件照片")
    @ApiOperationSupport(order = 12)
    @RequestMapping(value = "cust/saveImage", method = RequestMethod.POST)
    public RestResponse<SaveImageResponse> saveImage(@ParameterObject SaveImageRequest  request, @RequestParam(value="frontImage", required=false) MultipartFile frontImage) {
        return RestResponse.success();
    }

    /**
     * 查询身份证人脸图片
     * @param request
     * @return
     */
    @Operation(summary = "查询身份证人脸图片", description = "查询身份证人脸图片")
    @ApiOperationSupport(order = 13)
    @RequestMapping(value = "cust/getIdentificationResult", method = RequestMethod.POST)
    public RestResponse<IdentificationResultResponse> getIdentificationResult(@ParameterObject IdentificationRequest request) {
        return RestResponse.success();
    }

    @Operation(summary = "查询产品信息", description = "查询商品信息")
    @ApiOperationSupport(order = 14)
    @RequestMapping(value = "product/queryProduct", method = RequestMethod.POST)
    public RestResponse<QueryProductResponse> queryProduct(@ParameterObject AppCommonRequset requset){
        return RestResponse.success();
    }
    @Operation(summary = "试算接口", description = "试算接口")
    @ApiOperationSupport(order = 15)
    @RequestMapping(value = "product/preAmount", method = RequestMethod.POST)
    public RestResponse<PreAmountResponse> preAmount(@ParameterObject PreAmountRequest request){
        return RestResponse.success();
    }


    @Operation(summary = "分期-产品查询", description = "分期-产品查询")
    @ApiOperationSupport(order = 16)
    @RequestMapping(value = "installment/queryProductInstallment", method = RequestMethod.POST)
    public RestResponse<QueryProductInstallmentResponse> queryProductInstallment(@ParameterObject AppCommonRequset request){
        return RestResponse.success();
    }

    @Operation(summary = "分期-试算", description = "分期-试算")
    @ApiOperationSupport(order = 17)
    @RequestMapping(value = "installment/preAmountInstallment", method = RequestMethod.POST)
    public RestResponse<PreAmountResponse> preAmountInstallment(@ParameterObject PreAmountRequest request){
        return RestResponse.success();
    }

    /**
     * 添加银行卡
     * @param bankCardRequst
     * @return
     */
    @Operation(summary = "添加银行卡", description = "添加银行卡")
    @ApiOperationSupport(order = 18)
    @RequestMapping(value = "cust/addBank", method = RequestMethod.POST)
    public RestResponse addBank(@ParameterObject BankCardRequst bankCardRequst) {
        return RestResponse.success();
    }
    /**
     * 添加银行卡-多银行卡接口
     * @param bankCardRequst
     * @return
     */
    @Operation(summary = "添加银行卡-多银行卡接口", description = "添加银行卡-多银行卡接口（配合bankCardMulList使用）")
    @ApiOperationSupport(order = 19)
    @RequestMapping(value = "cust/addBankMul", method = RequestMethod.POST)
    public RestResponse addBankMul(@ParameterObject BankCardRequst bankCardRequst) {
        return RestResponse.success();
    }

    /**
     * 查询收款信息
     * @param request
     * @return
     */
    @Operation(summary = "查询收款信息", description = "查询收款信息")
    @ApiOperationSupport(order = 20)
    @RequestMapping(value = "cust/bankCardList", method = RequestMethod.POST)
    public RestResponse<BankCardListResponse> bankCardList(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    /**
     * 查询收款信息-多银行卡接口
     * @param request
     * @return
     */
    @Operation(summary = "查询收款信息-多银行卡接口", description = "查询收款信息-多银行卡接口")
    @ApiOperationSupport(order = 21)
    @RequestMapping(value = "cust/bankCardMulList", method = RequestMethod.POST)
    public RestResponse<BankCardListMulResponse> bankCardMulList(@ParameterObject AppCommonRequset request) {
        return RestResponse.success();
    }

    /**
     * 推荐banner
     * @return
     */
    @Operation(summary = "推荐banner", description = "推荐banner")
    @ApiOperationSupport(order = 22)
    @RequestMapping(value = "cust/vipProducts", method = RequestMethod.POST)
    public RestResponse<VipProductsResponse> vipProducts() {
        return RestResponse.success();
    }

    /**
     * 保存客户文件
     * @param request
     * @return
     */
    @Operation(summary = "保存客户文件", description = "保存客户文件")
    @ApiOperationSupport(order = 23)
    @RequestMapping(value = "cust/saveCustFile", method = RequestMethod.POST)
    public RestResponse saveCustFile(@ParameterObject CustFileReuqest request) {
        return RestResponse.success();
    }
    /**
     * 查询客户文件
     * @param request
     * @return
     */
    @Operation(summary = "查询客户文件", description = "查询客户文件")
    @ApiOperationSupport(order = 24)
    @RequestMapping(value = "cust/queryCustFiles", method = RequestMethod.POST)
    public RestResponse queryCustFiles(@ParameterObject CustFileReuqest request) {
        return RestResponse.success();
    }
}
