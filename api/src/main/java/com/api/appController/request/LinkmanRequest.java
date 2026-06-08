package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LinkmanRequest extends AppCommonRequset {
    @Schema(description = "传值传3")
    private Integer pageType;
    @Schema(description = "第一联系人手机号")
    private String phoneNumber;
    @Schema(description = "第一联系人名字")
    private String name;
    @Schema(description = "第一联系人关系选择的code")
    private String relationship;

    @Schema(description = "第二联系人手机号")
    private String phoneNumberSec;
    @Schema(description = "第二联系人名字")
    private String nameSec;
    @Schema(description = "第二联系人关系选择的code")
    private String relationshipSec;
}
