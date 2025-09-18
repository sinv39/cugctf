package com.cugctf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cugctf.entity.Team;
import com.cugctf.entity.TeamMember;
import com.cugctf.entity.TeamInvitation;
import com.cugctf.enums.TeamStatus;
import com.cugctf.enums.InvitationStatus;
import com.cugctf.enums.TeamMemberRole;

import java.util.List;

/**
 * 队伍服务接口
 */
public interface TeamService extends IService<Team> {
    
    /**
     * 创建队伍
     */
    Team createTeam(String name, Long captainId);
    
    /**
     * 解散队伍
     */
    boolean dissolveTeam(Long teamId, Long captainId);
    
    /**
     * 邀请用户加入队伍
     */
    boolean inviteUser(Long teamId, Long inviterId, Long inviteeId);
    
    /**
     * 接受邀请
     */
    boolean acceptInvitation(Long invitationId, Long userId);
    
    /**
     * 拒绝邀请
     */
    boolean rejectInvitation(Long invitationId, Long userId);
    
    /**
     * 离开队伍
     */
    boolean leaveTeam(Long teamId, Long userId);
    
    /**
     * 移除队员
     */
    boolean removeMember(Long teamId, Long captainId, Long memberId);
    
    /**
     * 获取用户所在的队伍
     */
    List<Team> getUserTeams(Long userId);
    
    /**
     * 获取队伍成员列表
     */
    List<TeamMember> getTeamMembers(Long teamId);
    
    /**
     * 获取用户的待处理邀请
     */
    List<TeamInvitation> getUserPendingInvitations(Long userId);
    
    /**
     * 检查用户是否在队伍中
     */
    boolean isUserInTeam(Long userId);
    
    /**
     * 检查用户是否为队长
     */
    boolean isUserCaptain(Long teamId, Long userId);
    
    /**
     * 获取队伍信息（包含成员信息）
     */
    Team getTeamWithMembers(Long teamId);
}
