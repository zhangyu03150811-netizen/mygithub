package com.api.controller.vo;

import com.api.controller.vo.common.CommonRequset;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class IdentificationRequestV2 {
    private String type;
    private String rfc;
    private String bizToken;
    private MultipartFile frontImageReplace;
//    private MultipartFile backImage;
}
