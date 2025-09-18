package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 消息类型枚举
 */
public enum MessageType {
    INVITATION("INVITATION", "邀请"),
    ANNOUNCEMENT("ANNOUNCEMENT", "公告"),
    SYSTEM("SYSTEM", "系统消息");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    MessageType(String key, String value) {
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
