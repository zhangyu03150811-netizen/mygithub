package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class IdentificationResultResponse {
    private String names;
    private String surnames;
    @Schema(description = "\"1\" 已上传身份证正面")
    private String cardFrontFlag;
    @Schema(description = "身份证正面图片url")
    private String cardFrontUrl;
    @Schema(description = "身份证反面后台相对地址(反面未修改, 修改正面时, 保存图片地址使用此参数返回的数据)")
    private String cardFrontOgUrl;
    @Schema(description = "\"1\" 已上传身份证背面")
    private String cardBackFlag;
    @Schema(description = "身份证反面图片url")
    private String cardBackUrl;
    @Schema(description = "身份证正面后台相对地址(正面未修改, 修改反面时, 保存图片地址使用此参数返回的数据)")
    private String cardBackOgUrl;
    @Schema(description = "\"1\" 已上传人脸照片")
    private String faceVerified;
    private String faceSimilarity;
    @Schema(description = "人脸照片url(我的界面头像)")
    private String afaceUrl;
    @Schema(description = "人脸照片后台相对地址")
    private String afaceOgUrl;
    private String custInfoWorkFlag;
    private String custInfoBaseFlag;
    private String basicFlag;

    private String bankCardFlag;
    private String bankCardDesc;
    private String bankCardImagFlag;
    private String bankCardImagUrl;
    private String bankCardImagOrgUrl;
    private String bankCardImagOneFlag;
    private String bankCardImagOneUrl;
    private String bankCardImagOneOrgUrl;
    private String relationFlag;
    private String sfPayResult;
}
