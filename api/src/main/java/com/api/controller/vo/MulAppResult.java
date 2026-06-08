package com.api.controller.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Data
public class MulAppResult {
    private Integer ruleId;
    private boolean viewFLag;

    public static void main(String[] args) {
        BigDecimal number = new BigDecimal("123456789");
        DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
        String formattedNumber = decimalFormat.format(number);
        System.out.println(formattedNumber);
    }
}
