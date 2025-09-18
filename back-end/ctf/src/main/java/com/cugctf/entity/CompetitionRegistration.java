package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 比赛报名实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("competition_registrations")
public class CompetitionRegistration extends BaseEntity {
    
    @TableField("competition_id")
    private Long competitionId;
    
    @TableField("team_id")
    private Long teamId;
    
    @TableField("registered_at")
    private LocalDateTime registeredAt;
}
