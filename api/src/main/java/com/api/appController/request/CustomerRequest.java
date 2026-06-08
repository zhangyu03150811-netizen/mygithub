package com.api.appController.request;

import com.api.appController.request.common.AppCommonRequset;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CustomerRequest extends AppCommonRequset {

    // 1个人信息，2工作信息，3联系人信息，4身份信息，5收款信息,6信用页面
    @Schema(description = "1个人信息，2工作信息，3联系人信息，4身份信息，5收款信息,6信用页面")
    private Integer pageType;
    @Schema(description = "姓名")
    private String names;
    @Schema(description = "姓氏")
    private String surnames;
    @Schema(description = "身份证号")
    private String curp;
    @Schema(description = "证件类型")
    private String curpType;
    @Schema(description = "性别，数据字典code: sex")
    private String sex;
    @Schema(description = "出生日期")
    private String birthDay;
    @Schema(description = "婚姻状况---选择字典对应的code， 数据字典code：maritalStatus")
    private String maritalStatus;
    @Schema(description = "孩子数量---对应的code, 非空时, 保存接口传入此参数，数据字典code：numberOfChildren")
    private String numberOfChildren;
    @Schema(description = "教育水平， 数据字典code：educational")
    private String educational;
    @Schema(description = "邮政编码")
    private String codePin;
    @Schema(description = "家庭地址")
    private String homeAddress;
    @Schema(description = "填写地址")
    private String fullAddress;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "省name")
    private String residentialProvince;
    @Schema(description = "市name")
    private String residentialCity;
    //居住地址-区
    @Schema(description = "区name")
    private String residentialDistrict;
    //居住地址-省code
    @Schema(description = "省id，/anon/region接口获取")
    private String residentialProvinceCode;
    //居住地址-市code
    @Schema(description = "市id，/anon/region接口获取")
    private String residentialCityCode;
    //居住地址-区code
    @Schema(description = "区id，/anon/region接口获取")
    private String residentialDistrictCode;
    // 楼牌号
    @Schema(description = "楼号-门牌号")
    private String buildingNumber;
    // 工作信息
    @Schema(description = "工作类型， 数据字典code：workType")
    private String workType;
    @Schema(description = "收入水平， 数据字典code：incomeLevel")
    private String incomeLevel;
    @Schema(description = "收入来源， 数据字典code：sourceOfIncome")
    private String sourceOfIncome;
    @Schema(description = "工作年限code， 数据字典code：workYears")
    private String workYears;
    // 公司名称
    @Schema(description = "公司名字")
    private String companyName;
    // 公司电话
    @Schema(description = "公司电话")
    private String companyPhone;
    // 公司地址
    @Schema(description = "公司地址")
    private String companyAddress;
    @Schema(description = "行业， 数据字典code：position")
    private String position;
    @Schema(description = "家庭人数， 数据字典code：familySize")
    private String familySize;
    @Schema(description = "贷款用途， 数据字典code：loanPurpose")
    private String loanPurpose;

    // 联系人信息
    @Schema(description = "第一联系人 电话号码")
    private String phoneNumber;
    @Schema(description = "第一联系人 姓名")
    private String name;
    @Schema(description = "第一联系人 关系对应的code， 数据字典code：relationship")
    private String relationship;
    @Schema(description = "第二联系人 电话号码")
    private String phoneNumberSec;
    @Schema(description = "第二联系人 姓名")
    private String nameSec;
    @Schema(description = "第二联系人 关系对应的code， 数据字典code：secRelationship")
    private String relationshipSec;

    @Schema(description = "发薪日")
    private String payday;
    @Schema(description = "问题1 code ，具体问题以文档为准")
    private String question1;
    @Schema(description = "问题2 code ，具体问题以文档为准")
    private String question2;
    @Schema(description = "问题3 code ，具体问题以文档为准")
    private String question3;
    @Schema(description = "问题4 code ，具体问题以文档为准")
    private String question4;
    @Schema(description = "问题5 code ，具体问题以文档为准")
    private String question5;
    @Schema(description = "问题6 code ，具体问题以文档为准")
    private String question6;
    @Schema(description = "问题7 code ，具体问题以文档为准")
    private String question7;
    @Schema(description = "问题8 code ，具体问题以文档为准")
    private String question8;
    @Schema(description = "问题9 code ，具体问题以文档为准")
    private String question9;
    @Schema(description = "问题10 code ，具体问题以文档为准")
    private String question10;
    @Schema(description = "问题11 code ，具体问题以文档为准")
    private String question11;
    @Schema(description = "问题12 code ，具体问题以文档为准")
    private String question12;
    @Schema(description = "问题13 code ，具体问题以文档为准")
    private String question13;
    @Schema(description = "问题14 code ，具体问题以文档为准")
    private String question14;
    @Schema(description = "问题15 code ，具体问题以文档为准")
    private String question15;
    @Schema(description = "问题16 code ，具体问题以文档为准")
    private String question16;
    @Schema(description = "问题17 code ，具体问题以文档为准")
    private String question17;
    @Schema(description = "问题18 code ，具体问题以文档为准")
    private String question18;
    @Schema(description = "问题19 code ，具体问题以文档为准")
    private String question19;
    @Schema(description = "问题20 code ，具体问题以文档为准")
    private String question20;


}
