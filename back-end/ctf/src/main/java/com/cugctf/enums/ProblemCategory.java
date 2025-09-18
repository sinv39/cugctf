package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 题目分类枚举
 */
public enum ProblemCategory {
    MISC("MISC", "杂项"),
    REVERSE("REVERSE", "逆向工程"),
    CRYPTO("CRYPTO", "密码学"),
    PWN("PWN", "二进制利用"),
    WEB("WEB", "Web安全");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    ProblemCategory(String key, String value) {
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
