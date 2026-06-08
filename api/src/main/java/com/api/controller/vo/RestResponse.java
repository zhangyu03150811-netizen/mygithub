package com.api.controller.vo;




import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Map;

/**
 * author: panyanan
 * date: 2017-11-20
 * **/
public class RestResponse<T> implements Serializable{
    @Schema(description = "返回码 1000-成功" +
            "，-1001-token登陆实效，前端需根据此code判断是否需要重新登陆", example = "1000")
    private int code = ResponseCode.SUCCESS.getCode();
    @Schema(description = "返回信息", example = "request success")
    private String msg = "request success";
    @Schema(description = "返回数据")
    private T data;

    public RestResponse() {
    }

    public RestResponse(T data) {
        this.data = data;
    }

    public RestResponse(ResponseCode responseCode) {
        if (responseCode != null) {
            this.code = responseCode.getCode();
            this.msg = responseCode.getName();
        }
    }

    public RestResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private RestResponse(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    private RestResponse(int code, String message, Map<String, String> error, Object exception, T data) {
        super();
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public T getData() {
        return data;
    }

    public String getMsg() {
        return msg;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setData(T data) {
        this.data = data;
    }

    public static <T> RestResponse<T> response(int code, String message) {
        return new RestResponse<T>(code, message);
    }

    public static <T> RestResponse<T> response(int code, String message, T result) {
        return new RestResponse<T>(code, message, result);
    }

    public static <T> RestResponse<T> response(int code, String message,Map<String, String> error,T result) {
        return new RestResponse<T>(code, message,error,null, result);
    }

    public static <T> RestResponse<T> success() {
        return response(ResponseCode.SUCCESS.getCode(), "request success", null);
    }

    public static <T> RestResponse<T> success(T result) {
        return response(ResponseCode.SUCCESS.getCode(), "request success", result);
    }

    public static <T> RestResponse<T> success(String message) {
        return response(ResponseCode.SUCCESS.getCode(), message, null);
    }

    public static <T> RestResponse<T> success(String message, T result) {
        return response(ResponseCode.SUCCESS.getCode(), message, result);
    }

    public static <T> RestResponse<T> loginRequired() {
        return response(ResponseCode.INVALID_TOKEN.getCode(), ResponseCode.INVALID_TOKEN.getName(), null);
    }

    public static <T> RestResponse<T> caughtException() {
        return response(ResponseCode.SYS_EXCEPTION.getCode(), "system exception", null);
    }

    public static <T> RestResponse<T> caughtException(String message) {
        return response(ResponseCode.SYS_EXCEPTION.getCode(), message, null);
    }
    public static <T> RestResponse<T> caughtException(ResponseCode responseCode) {
        return response(responseCode.getCode(), responseCode.getName(), null);
    }

    public static <T> RestResponse<T> caughtException(String message, Map<String, String> error) {
        return response(ResponseCode.SYS_EXCEPTION.getCode(), message, error, null);
    }



    public static <T> RestResponse<T> fail(String message) {
        return response(ResponseCode.FAIL.getCode(), message, null);
    }

}
