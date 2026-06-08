package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AppImageResponse {
    @Schema(description = "链接地址")
    private String url;
    private String ext1;
    private String ext2;
    private String ext3;
}
