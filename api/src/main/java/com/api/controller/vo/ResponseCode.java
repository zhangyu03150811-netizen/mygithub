package com.api.controller.vo;

import lombok.Getter;

/**
 * @Auther: zzd
 * @Dscription: 返回状态码
 * @Date: Create in 2017/11/20 14:29
 **/
public enum ResponseCode {

    /**
     * ######通用码值
              未登录 -1001
              没权限 -1002
             系统错误 -1000
     **/
    SYS_EXCEPTION(-1000,"系统繁忙，请稍后再试"),
    INVALID_TOKEN(-1001,"请登录"),
    NO_PERMISSION(-1002,"没有足够的权限"),
    INVALID_PARAM(-1003,"无效的参数"),

    CHECK_PARAM(-1030,"参数校验失败"),

    APP_VERSION_UPDATE(-1006,"App 版本强制更新"),
    RETURN_EMPTY(-1007,"返回结果为空"),
    TOO_MANY_REQUESTS(-1005,"接口请求频率超过最大次数"),
    APPSSID_IS_EXIST(-1008,"此租户id已存在"),
    VIDEO_VERIFICATION_FAILED(-1009,"视频验证失败"),
    WITHIN_ONE_HOUR(-1010,"上传时间在1小时以内"),
    FACIAL_ID_VERIFICATION_FAILED(-1011,"人脸身份证验证失败"),
    //危地马拉特殊逻辑：
    FRI_NOT_REGISTER(-1016, "fri not register"),
    NOTIFICATION(4000,"前端不判断，直接弹出提示语"),

    //1000 通用代码
    SUCCESS(1000, "成功"),


    /**
     * 订单 2000+
     * */
    TRADE_NOTIFICATION(2000,"bad request"),
    ALREADY_CONFIRMED(2030,"该货盘已生成订单,不能重复配载"),
    /**
     * 用户 3000+
     * */
    TRACE_NOTIFICATION(3000,"bad request"),

    AUTH_USER_FAIL(3001,"用户身份不存在"),
    NICK_PASSWORD_FAIL(3002,"用户登陆密码错误"),



    GATE_INVALID_PARAM(-1010,"参数有误!"),
    GATE_INVALID_SIGN(-1011,"签名有误!"),
    UC_ERROR_DATAFORMAT(-1012,"接口返回格式有改动"),
    UC_ERROR_HTTPTIMEOUT(-1013,"接口调用失败"),

    APPLY_REDUCTION_AMT_FAILED(5002,"applyReduction failed"),
    UC_ERROR_USERDISABLE(-1014,"当前登录用户已被禁用!"),

    PAY_SUCCESS(-3000, "Payment has been successful"),

    FAIL(5000, "失败"),
    PAY_FAIL(6666, "针对金额小于0"),
    OVERDUE_CHECK(5001, "失败"),
    APKMULAPP_CHECK(-8888,"非本包子产品"),
    ;
    @Getter
    private int code;

    @Getter
    private String name;

    ResponseCode(int code, String name) {
        this.code = code;
        this.name = name;
    }

}

