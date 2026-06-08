package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BankCardListMulResponse {
    @Schema(description = "身份证号")
    private String curp;
    @Schema(description = "collectionType=\"1\", 银行名称, collectionType=\"2\", 电子钱包名称")
    private String bankName;
//    private String bankaccountid;
    @Schema(description = "collectionType=\"1\", 数据字典bankNameList对应的code")
    private String bankCode;
//    private String bankNameDesc;
    @Schema(description = "银行卡类型code")
    private String bankAccountType;
    @Schema(description = "银行卡类型")
    private String bankAccountTypeDesc;
    @Schema(description = "银行帐号")
    private String bankAccountNumber;
//    private String expireDate;
//    private String cwCode;
    @Schema(description = "收款方式（1为银行卡）----code")
    private String collectionType;
    @Schema(description = "收款方式（1为银行卡）")
    private String collectionTypeDesc;

    @Schema(description = "银行卡编号，提交订单时需要传过来")
    private String bankCardId;

    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "生日 格式 dd-MM-yyyy")
    private String birthDay;
}
