package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.dto.*;
import com.cugctf.entity.Team;
import com.cugctf.entity.TeamMember;
import com.cugctf.entity.TeamInvitation;
import com.cugctf.service.TeamService;
import com.cugctf.service.UserService;
import com.cugctf.entity.User;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 队伍控制器
 */
@Slf4j
@RestController
@RequestMapping("/teams")
public class TeamController {
    
    @Autowired
    private TeamService teamService;
    
    @Autowired
    private UserService userService;
    
    /**
     * 创建队伍
     */
    @PostMapping
    public Result<Team> createTeam(@Valid @RequestBody CreateTeamRequest request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            Team team = teamService.createTeam(request.getName(), user.getId());
            return Result.success("队伍创建成功", team);
        } catch (Exception e) {
            log.error("创建队伍失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 解散队伍
     */
    @DeleteMapping("/{teamId}")
    public Result<Object> dissolveTeam(@PathVariable Long teamId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.dissolveTeam(teamId, user.getId());
            if (success) {
                return Result.success("队伍解散成功");
            } else {
                return Result.error("队伍解散失败");
            }
        } catch (Exception e) {
            log.error("解散队伍失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 邀请用户加入队伍
     */
    @PostMapping("/{teamId}/invite")
    public Result<Object> inviteUser(@PathVariable Long teamId, @Valid @RequestBody InviteUserRequest request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.inviteUser(teamId, user.getId(), request.getInviteeId());
            if (success) {
                return Result.success("邀请发送成功");
            } else {
                return Result.error("邀请发送失败");
            }
        } catch (Exception e) {
            log.error("邀请用户失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 接受邀请
     */
    @PostMapping("/invitations/{invitationId}/accept")
    public Result<Object> acceptInvitation(@PathVariable Long invitationId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.acceptInvitation(invitationId, user.getId());
            if (success) {
                return Result.success("邀请接受成功");
            } else {
                return Result.error("邀请接受失败");
            }
        } catch (Exception e) {
            log.error("接受邀请失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 拒绝邀请
     */
    @PostMapping("/invitations/{invitationId}/reject")
    public Result<Object> rejectInvitation(@PathVariable Long invitationId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.rejectInvitation(invitationId, user.getId());
            if (success) {
                return Result.success("邀请拒绝成功");
            } else {
                return Result.error("邀请拒绝失败");
            }
        } catch (Exception e) {
            log.error("拒绝邀请失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 离开队伍
     */
    @PostMapping("/{teamId}/leave")
    public Result<Object> leaveTeam(@PathVariable Long teamId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.leaveTeam(teamId, user.getId());
            if (success) {
                return Result.success("离开队伍成功");
            } else {
                return Result.error("离开队伍失败");
            }
        } catch (Exception e) {
            log.error("离开队伍失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 移除队员
     */
    @DeleteMapping("/{teamId}/members/{memberId}")
    public Result<Object> removeMember(@PathVariable Long teamId, @PathVariable Long memberId) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = teamService.removeMember(teamId, user.getId(), memberId);
            if (success) {
                return Result.success("移除队员成功");
            } else {
                return Result.error("移除队员失败");
            }
        } catch (Exception e) {
            log.error("移除队员失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取用户所在的队伍
     */
    @GetMapping("/my")
    public Result<List<Team>> getMyTeams() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            List<Team> teams = teamService.getUserTeams(user.getId());
            return Result.success(teams);
        } catch (Exception e) {
            log.error("获取用户队伍失败: {}", e.getMessage());
            return Result.error("获取用户队伍失败");
        }
    }
    
    /**
     * 获取队伍成员列表
     */
    @GetMapping("/{teamId}/members")
    public Result<List<TeamMember>> getTeamMembers(@PathVariable Long teamId) {
        try {
            List<TeamMember> members = teamService.getTeamMembers(teamId);
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取队伍成员失败: {}", e.getMessage());
            return Result.error("获取队伍成员失败");
        }
    }
    
    /**
     * 获取用户的待处理邀请
     */
    @GetMapping("/invitations/pending")
    public Result<List<TeamInvitation>> getPendingInvitations() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            List<TeamInvitation> invitations = teamService.getUserPendingInvitations(user.getId());
            return Result.success(invitations);
        } catch (Exception e) {
            log.error("获取待处理邀请失败: {}", e.getMessage());
            return Result.error("获取待处理邀请失败");
        }
    }
}
