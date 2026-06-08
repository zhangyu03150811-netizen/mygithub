package com.api.appController.response;

import com.api.appController.request.common.CValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class AppValueResponse {
    @Schema(description = "电话列表数据")
    private List<CValue> mobiles;
    @Schema(description = "whatsapp列表数据")
    private List<CValue> whatsapps;
    @Schema(description = "Email列表数据")
    private List<CValue> emails;
}
