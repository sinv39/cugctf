package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 邀请状态枚举
 */
public enum InvitationStatus {
    PENDING("PENDING", "待处理"),
    ACCEPTED("ACCEPTED", "已接受"),
    REJECTED("REJECTED", "已拒绝"),
    EXPIRED("EXPIRED", "已过期");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    InvitationStatus(String key, String value) {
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
