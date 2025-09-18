package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 用户角色枚举
 */
public enum UserRole {
    STUDENT("STUDENT", "学生"),
    ADMIN("ADMIN", "管理员");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    UserRole(String key, String value) {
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
