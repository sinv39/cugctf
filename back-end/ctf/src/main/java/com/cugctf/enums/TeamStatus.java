package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 队伍状态枚举
 */
public enum TeamStatus {
    ACTIVE("ACTIVE", "正常"),
    DISSOLVED("DISSOLVED", "已解散");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    TeamStatus(String key, String value) {
        this.key = key;
        this.value = value;
    }
    
    public String getKey() {
        return key;
    }
    
    public String getValue() {
        return value;
    }
}
