package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BankCardRequst extends AppCommonRequset {
    @Schema(description = "数据字典bankNameList对应的code")
    private String bankCode;
    @Schema(description = "数据字典bankNameList对应的value")
    private String bankName;
    @Schema(description = "卡类型，数据字典code：bankAccountType")
    private String bankAccountType;
    @Schema(description = "账号")
    private String bankAccountNumber;
    @Schema(description = "身份证号")
    private String curp;
    private String bankCardUrl;
    private String bankCardOneUrl;
    @Parameter(name = "orderFaildAddFlag", schema = @Schema(description = "是否为放款失败修改银行卡 1-是，放款失败的时候必传", example = "1"), required = false)
    private String orderFaildAddFlag;
    @Parameter(name = "orderId", schema = @Schema(description = "订单ID，放款失败的时候必传", example = "1"), required = false)
    private Long orderId;

    private String expireDate;
    private String cwCode;
    @Schema(description = "收款方式，数据字典code：collectionType")
    private String collectionType;

    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "生日 格式 dd-MM-yyyy")
    private String birthDay;
}
