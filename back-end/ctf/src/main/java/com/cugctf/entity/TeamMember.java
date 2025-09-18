package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.TeamMemberRole;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 队伍成员实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("team_members")
public class TeamMember extends BaseEntity {
    
    @TableField("team_id")
    private Long teamId;
    
    @TableField("user_id")
    private Long userId;
    
    @TableField("role")
    private TeamMemberRole role;
    
    @TableField("joined_at")
    private LocalDateTime joinedAt;
}
