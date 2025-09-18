package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.CompetitionStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 比赛实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("competitions")
public class Competition extends BaseEntity {
    
    @TableField("name")
    private String name;
    
    @TableField("description")
    private String description;
    
    @TableField("start_time")
    private LocalDateTime startTime;
    
    @TableField("end_time")
    private LocalDateTime endTime;
    
    @TableField("status")
    private CompetitionStatus status;
    
    @TableField("created_by")
    private Long createdBy;
}
