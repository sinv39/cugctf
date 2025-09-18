package com.cugctf.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 比赛状态枚举
 */
public enum CompetitionStatus {
    UPCOMING("UPCOMING", "即将开始"),
    ONGOING("ONGOING", "进行中"),
    FINISHED("FINISHED", "已结束");
    
    @EnumValue
    private final String key;
    
    @JsonValue
    private final String value;
    
    CompetitionStatus(String key, String value) {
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
