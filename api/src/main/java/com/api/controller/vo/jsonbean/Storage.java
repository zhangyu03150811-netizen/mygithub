package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Storage {
    private String ram_total_size;
    private String ram_usable_size;
    private String memory_card_size;
    private String memory_card_usable_size;
    private String memory_card_size_use;
    private String internal_storage_total;
    private String internal_storage_usable;
    private Integer contain_sd;
    private Integer extra_sd;
    private String ram_total_pre_size;
    private String app_max_memory;
    private String app_available_memory;
    private String app_free_memory;
}