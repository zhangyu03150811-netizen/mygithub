package com.api.controller;
import com.alibaba.fastjson.JSON;
import com.api.controller.vo.OrderRequest;
import com.api.controller.vo.RestResponse;
import com.api.controller.vo.common.CommonRequset;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/test")
@Slf4j
public class AppTestController {
    /**
     * 首页接口
     * @Subject CUserInfo cUserInfo
     * @param request
     * @return
     */
    @Operation(summary = "Get User by ID", description = "Retrieve user information by ID")
    @RequestMapping(value = "/index", method = RequestMethod.POST, consumes = "application/x-www-form-urlencoded")
    public RestResponse<OrderRequest> index(@ParameterObject CommonRequset request) {
        log.info(JSON.toJSONString(request));
        return RestResponse.success();
    }

    @RequestMapping(value = "/status", method = RequestMethod.POST)
    public ResponseEntity<Object> status() {
        String result = "SUCCESS";
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
