package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.TeamStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 队伍实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("teams")
public class Team extends BaseEntity {
    
    @TableField("name")
    private String name;
    
    @TableField("captain_id")
    private Long captainId;
    
    @TableField("status")
    private TeamStatus status;
    
    @TableField("dissolved_at")
    private LocalDateTime dissolvedAt;
}
