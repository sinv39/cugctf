package com.cugctf.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cugctf.entity.Team;
import com.cugctf.entity.TeamMember;
import com.cugctf.entity.TeamInvitation;
import com.cugctf.enums.TeamStatus;
import com.cugctf.enums.InvitationStatus;
import com.cugctf.enums.TeamMemberRole;
import com.cugctf.mapper.TeamMapper;
import com.cugctf.mapper.TeamMemberMapper;
import com.cugctf.mapper.TeamInvitationMapper;
import com.cugctf.service.TeamService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 队伍服务实现类
 */
@Slf4j
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team> implements TeamService {
    
    @Autowired
    private TeamMapper teamMapper;
    
    @Autowired
    private TeamMemberMapper teamMemberMapper;
    
    @Autowired
    private TeamInvitationMapper teamInvitationMapper;
    
    @Override
    @Transactional
    public Team createTeam(String name, Long captainId) {
        // 检查用户是否已在队伍中
        if (isUserInTeam(captainId)) {
            throw new RuntimeException("用户已在队伍中");
        }
        
        // 创建队伍
        Team team = new Team();
        team.setName(name);
        team.setCaptainId(captainId);
        team.setStatus(TeamStatus.ACTIVE);
        save(team);
        
        // 添加队长为成员
        TeamMember member = new TeamMember();
        member.setTeamId(team.getId());
        member.setUserId(captainId);
        member.setRole(TeamMemberRole.CAPTAIN);
        member.setJoinedAt(LocalDateTime.now());
        teamMemberMapper.insert(member);
        
        return team;
    }
    
    @Override
    @Transactional
    public boolean dissolveTeam(Long teamId, Long captainId) {
        Team team = getById(teamId);
        if (team == null) {
            throw new RuntimeException("队伍不存在");
        }
        
        if (!team.getCaptainId().equals(captainId)) {
            throw new RuntimeException("只有队长可以解散队伍");
        }
        
        // 更新队伍状态
        team.setStatus(TeamStatus.DISSOLVED);
        team.setDissolvedAt(LocalDateTime.now());
        updateById(team);
        
        return true;
    }
    
    @Override
    public boolean inviteUser(Long teamId, Long inviterId, Long inviteeId) {
        Team team = getById(teamId);
        if (team == null) {
            throw new RuntimeException("队伍不存在");
        }
        
        if (!isUserCaptain(teamId, inviterId)) {
            throw new RuntimeException("只有队长可以邀请用户");
        }
        
        // 检查是否有待处理的邀请
        if (teamInvitationMapper.countPendingInvitation(teamId, inviteeId) > 0) {
            throw new RuntimeException("已存在待处理的邀请");
        }
        
        // 创建邀请
        TeamInvitation invitation = new TeamInvitation();
        invitation.setTeamId(teamId);
        invitation.setInviterId(inviterId);
        invitation.setInviteeId(inviteeId);
        invitation.setStatus(InvitationStatus.PENDING);
        teamInvitationMapper.insert(invitation);
        
        return true;
    }
    
    @Override
    @Transactional
    public boolean acceptInvitation(Long invitationId, Long userId) {
        TeamInvitation invitation = teamInvitationMapper.selectById(invitationId);
        if (invitation == null) {
            throw new RuntimeException("邀请不存在");
        }
        
        if (!invitation.getInviteeId().equals(userId)) {
            throw new RuntimeException("无权操作此邀请");
        }
        
        if (invitation.getStatus() != InvitationStatus.PENDING) {
            throw new RuntimeException("邀请已处理");
        }
        
        // 检查用户是否已在队伍中
        if (isUserInTeam(userId)) {
            throw new RuntimeException("用户已在队伍中");
        }
        
        // 更新邀请状态
        invitation.setStatus(InvitationStatus.ACCEPTED);
        invitation.setRespondedAt(LocalDateTime.now());
        teamInvitationMapper.updateById(invitation);
        
        // 添加用户到队伍
        TeamMember member = new TeamMember();
        member.setTeamId(invitation.getTeamId());
        member.setUserId(userId);
        member.setRole(TeamMemberRole.MEMBER);
        member.setJoinedAt(LocalDateTime.now());
        teamMemberMapper.insert(member);
        
        return true;
    }
    
    @Override
    public boolean rejectInvitation(Long invitationId, Long userId) {
        TeamInvitation invitation = teamInvitationMapper.selectById(invitationId);
        if (invitation == null) {
            throw new RuntimeException("邀请不存在");
        }
        
        if (!invitation.getInviteeId().equals(userId)) {
            throw new RuntimeException("无权操作此邀请");
        }
        
        if (invitation.getStatus() != InvitationStatus.PENDING) {
            throw new RuntimeException("邀请已处理");
        }
        
        // 更新邀请状态
        invitation.setStatus(InvitationStatus.REJECTED);
        invitation.setRespondedAt(LocalDateTime.now());
        teamInvitationMapper.updateById(invitation);
        
        return true;
    }
    
    @Override
    @Transactional
    public boolean leaveTeam(Long teamId, Long userId) {
        Team team = getById(teamId);
        if (team == null) {
            throw new RuntimeException("队伍不存在");
        }
        
        // 检查是否为队长
        if (team.getCaptainId().equals(userId)) {
            throw new RuntimeException("队长不能离开队伍，请先解散队伍或转移队长权限");
        }
        
        // 删除成员关系
        teamMemberMapper.delete(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<TeamMember>()
                .eq("team_id", teamId)
                .eq("user_id", userId)
        );
        
        return true;
    }
    
    @Override
    @Transactional
    public boolean removeMember(Long teamId, Long captainId, Long memberId) {
        Team team = getById(teamId);
        if (team == null) {
            throw new RuntimeException("队伍不存在");
        }
        
        if (!isUserCaptain(teamId, captainId)) {
            throw new RuntimeException("只有队长可以移除队员");
        }
        
        // 检查是否为队长本人
        if (team.getCaptainId().equals(memberId)) {
            throw new RuntimeException("不能移除队长");
        }
        
        // 删除成员关系
        teamMemberMapper.delete(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<TeamMember>()
                .eq("team_id", teamId)
                .eq("user_id", memberId)
        );
        
        return true;
    }
    
    @Override
    public List<Team> getUserTeams(Long userId) {
        return teamMapper.findByUserId(userId);
    }
    
    @Override
    public List<TeamMember> getTeamMembers(Long teamId) {
        return teamMemberMapper.findByTeamId(teamId);
    }
    
    @Override
    public List<TeamInvitation> getUserPendingInvitations(Long userId) {
        return teamInvitationMapper.findPendingByInviteeId(userId);
    }
    
    @Override
    public boolean isUserInTeam(Long userId) {
        return teamMemberMapper.countByUserId(userId) > 0;
    }
    
    @Override
    public boolean isUserCaptain(Long teamId, Long userId) {
        Team team = getById(teamId);
        return team != null && team.getCaptainId().equals(userId);
    }
    
    @Override
    public Team getTeamWithMembers(Long teamId) {
        Team team = getById(teamId);
        if (team != null) {
            List<TeamMember> members = getTeamMembers(teamId);
            // 这里可以设置成员列表到team对象中，如果需要的话
        }
        return team;
    }
}
