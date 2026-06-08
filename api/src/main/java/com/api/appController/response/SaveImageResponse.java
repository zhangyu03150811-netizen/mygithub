package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SaveImageResponse {
    @Schema(description = "年龄")
    private String age;
    @Schema(description = "身份证号")
    private String curp;
    @Schema(description = "姓名")
    private String names;
    @Schema(description = "姓氏")
    private String surnames;
    @Schema(description = "出生日期")
    private String birthDay;
    @Schema(description = "性别code")
    private String sex;
    @Schema(description = "性别")
    private String sexDesc;
}
