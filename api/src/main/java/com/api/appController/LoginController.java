package com.api.appController;
import com.api.appController.request.LoginRequest;
import com.api.appController.request.SmsRequest;
import com.api.appController.response.LoginResponse;
import com.api.appController.response.SmsResponse;
import com.api.controller.vo.RestResponse;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.api.annotations.ParameterObject;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "登录相关", description = "1")
@RestController
@RequestMapping(value = "/login")
@Slf4j
public class LoginController {

    @Operation(summary = "获取验证码", description = "获取验证码, 183/182开头手机号测试，验证码-1234")
    @ApiOperationSupport(order = 1)
    @RequestMapping(value = "/getVerifCode", method = RequestMethod.POST)
    public RestResponse<SmsResponse> getVerifCode(@ParameterObject SmsRequest smsRequest) {
        return RestResponse.success();
    }

    @Operation(summary = "登陆", description = "登陆")
    @ApiOperationSupport(order = 2)
    @RequestMapping(value = "/loginForSms", method = RequestMethod.POST)
    public RestResponse<LoginResponse> login(@ParameterObject LoginRequest loginRequest) {
        return RestResponse.success();
    }

}
