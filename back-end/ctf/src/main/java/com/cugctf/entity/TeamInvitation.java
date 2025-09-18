package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.InvitationStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 队伍邀请实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("team_invitations")
public class TeamInvitation extends BaseEntity {
    
    @TableField("team_id")
    private Long teamId;
    
    @TableField("inviter_id")
    private Long inviterId;
    
    @TableField("invitee_id")
    private Long inviteeId;
    
    @TableField("status")
    private InvitationStatus status;
    
    @TableField("responded_at")
    private LocalDateTime respondedAt;
}
