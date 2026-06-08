package com.api.controller.vo.jsonbean;
import com.alibaba.fastjson.annotation.JSONField;
import com.google.gson.annotations.SerializedName;
import lombok.Data;
@Data
public class Application {
    private String app_name;
    @JSONField(name = "package")
    @SerializedName("package")
    private String packageName;
    private Long in_time;
    private String version_name;
    private Integer app_type;
    private Integer version_code;
    private Integer flags;
    private Long up_time;

    public void setPackage(String packageV){
        this.packageName = packageV;
    }

}