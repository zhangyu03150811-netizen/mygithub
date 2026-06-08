package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LinkmanQueryRequest extends AppCommonRequset {
    @Schema(description = "传值传3")
    private Integer pageType;
}
