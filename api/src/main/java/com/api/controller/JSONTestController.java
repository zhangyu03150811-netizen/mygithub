package com.api.controller;

import com.alibaba.fastjson.JSON;
import com.api.controller.vo.RestResponse;
import com.api.controller.vo.jsonbean.JsonData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "JSON测试")
@RestController
@RequestMapping(value = "/test/json")
@Slf4j
public class JSONTestController {

    @Operation(summary = "JSON测试接口")
    @RequestMapping(value = "/msgFeature", method = RequestMethod.POST, consumes = "application/json")
    public RestResponse msgFeature(@RequestBody JsonData jsonData) {
        log.info(JSON.toJSONString(jsonData));
        return RestResponse.success();
    }

}
