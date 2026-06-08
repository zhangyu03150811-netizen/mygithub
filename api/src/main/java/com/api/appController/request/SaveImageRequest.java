package com.api.appController.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SaveImageRequest {
    @Schema(description = "type 00-正面 01-反面 02-人脸 04、05-OCR配合使用（正面:\"04\", 反面:\"05\"）06-单正面并OCR")
    private String type;
}
