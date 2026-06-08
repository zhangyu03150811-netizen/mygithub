package com.api.controller;

import com.alibaba.fastjson.JSON;
import com.api.controller.vo.IdentificationRequestV2;
import com.api.controller.vo.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "文件测试")
@RestController
@RequestMapping(value = "/test/file")
@Slf4j
public class FileTestController {
    @Operation(summary = "文件上传-带参数")
    @RequestMapping(value = "/saveImage", method = RequestMethod.POST)
    public RestResponse saveImage(@ParameterObject IdentificationRequestV2 request
            , @RequestParam(value="frontImage", required=false) MultipartFile frontImage) {

        log.info("file data >>> {}", JSON.toJSONString(request));

        log.info("file size >>> {}", frontImage.getSize());
        return RestResponse.success();
    }
}
