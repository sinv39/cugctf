package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 题目类型枚举
 */
public enum ProblemType {
    STATIC("STATIC", "静态题"),
    DYNAMIC("DYNAMIC", "动态题");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    ProblemType(String key, String value) {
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
