package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CustInfoBasicQueryResponse {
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
    @Schema(description = "性别")
    private String sex;
    private String sexDesc;
    @Schema(description = "出生日期")
    private String birthDay;
    @Schema(description = "婚姻状况---选择字典对应的code")
    private String maritalStatus;
    @Schema(description = "婚姻状况")
    private String maritalStatusDesc;

    @Schema(description = "孩子数量---对应的code, 非空时, 保存接口传入此参数")
    private String numberOfChildren;
    @Schema(description = "孩子数量")
    private String numberOfChildrenDesc;

    @Schema(description = "教育水平code")
    private String educational;
    @Schema(description = "教育水平")
    private String educationalDesc;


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
    @Schema(description = "省id")
    private String residentialProvinceCode;
    //居住地址-市code
    @Schema(description = "市id")
    private String residentialCityCode;
    //居住地址-区code
    @Schema(description = "区id")
    private String residentialDistrictCode;
    // 楼牌号
    @Schema(description = "楼号-门牌号")
    private String buildingNumber;
    // 工作信息
    @Schema(description = "工作状态code、墨西哥-工作职业code")
    private String workType;
    @Schema(description = "工作状态、墨西哥-工作职业")
    private String workTypeDesc;
    @Schema(description = "月收入code")
    private String incomeLevel;
    @Schema(description = "月收入")
    private String incomeLevelDesc;
    @Schema(description = "收入来源code/墨西哥 - 收入证明")
    private String sourceOfIncome;
    @Schema(description = "收入来源value/墨西哥 - 收入证明")
    private String sourceOfIncomeDesc;
    @Schema(description = "工作年限code")
    private String workYears;
    @Schema(description = "工作年限DESC")
    private String workYearsDesc;
    // 公司名称
    @Schema(description = "公司名字")
    private String companyName;
    // 公司电话
    @Schema(description = "公司电话")
    private String companyPhone;
    // 公司地址
    @Schema(description = "公司地址")
    private String companyAddress;
    @Schema(description = "职务code")
    private String position;
    @Schema(description = "职务")
    private String positionDesc;
    @Schema(description = "家庭人数")
    private String familySize;
    @Schema(description = "家庭规模描述")
    private String familySizeDesc;
    @Schema(description = "贷款用途code")
    private String loanPurpose;
    @Schema(description = "贷款用途")
    private String loanPurposeDesc;

    // 联系人信息
    @Schema(description = "第一联系人 电话号码")
    private String phoneNumber;
    @Schema(description = "第一联系人 姓名")
    private String name;
    @Schema(description = "第一联系人 关系对应的code")
    private String relationship;
    @Schema(description = "第二联系人 电话号码")
    private String phoneNumberSec;
    @Schema(description = "第二联系人 姓名")
    private String nameSec;
    @Schema(description = "第二联系人 关系对应的code")
    private String relationshipSec;

    @Schema(description = "居住类型code")
    private String houseType;
    @Schema(description = "居住类型")
    private String houseTypeDesc;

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

    @Schema(description = "问题1")
    private String question1Desc;
    @Schema(description = "问题2")
    private String question2Desc;
    @Schema(description = "问题3")
    private String question3Desc;
    @Schema(description = "问题4")
    private String question4Desc;
    @Schema(description = "问题5")
    private String question5Desc;
    @Schema(description = "问题6")
    private String question6Desc;
    @Schema(description = "问题7")
    private String question7Desc;
    @Schema(description = "问题8")
    private String question8Desc;
    @Schema(description = "问题9")
    private String question9Desc;
    @Schema(description = "问题10")
    private String question10Desc;
    @Schema(description = "问题11")
    private String question11Desc;
    @Schema(description = "问题12")
    private String question12Desc;
    @Schema(description = "问题13")
    private String question13Desc;
    @Schema(description = "问题14")
    private String question14Desc;
    @Schema(description = "问题15")
    private String question15Desc;
    @Schema(description = "问题16")
    private String question16Desc;
    @Schema(description = "问题17")
    private String question17Desc;
    @Schema(description = "问题18")
    private String question18Desc;
    @Schema(description = "问题19")
    private String question19Desc;
    @Schema(description = "问题20")
    private String question20Desc;
}
