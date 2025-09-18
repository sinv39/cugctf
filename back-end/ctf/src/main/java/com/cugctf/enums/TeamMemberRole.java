package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 队伍成员角色枚举
 */
public enum TeamMemberRole {
    CAPTAIN("CAPTAIN", "队长"),
    MEMBER("MEMBER", "队员");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    TeamMemberRole(String key, String value) {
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
