package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 容器状态枚举
 */
public enum ContainerStatus {
    STOPPED("STOPPED", "已停止"),
    STARTING("STARTING", "启动中"),
    RUNNING("RUNNING", "运行中"),
    STOPPING("STOPPING", "停止中");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    ContainerStatus(String key, String value) {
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
