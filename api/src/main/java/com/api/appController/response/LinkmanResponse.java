package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LinkmanResponse {
    @Schema(description = "第一联系人手机号")
    private String phoneNumber;
    @Schema(description = "第一联系人名字")
    private String name;
    private String surname;
    @Schema(description = "第一联系人关系选择的code")
    private String relationship;
    @Schema(description = "第一联系人关系")
    private String relationshipName;
    @Schema(description = "第二联系人手机号")
    private String phoneNumberSec;
    @Schema(description = "第二联系人名字")
    private String nameSec;
    private String surnameSec;
    @Schema(description = "第二联系人关系选择的code")
    private String relationshipSec;
    @Schema(description = "第二联系人关系")
    private String relationshipSecName;
}
