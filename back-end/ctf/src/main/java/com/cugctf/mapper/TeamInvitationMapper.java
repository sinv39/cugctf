package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.TeamInvitation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 队伍邀请数据访问层
 */
@Mapper
public interface TeamInvitationMapper extends BaseMapper<TeamInvitation> {
    
    /**
     * 根据被邀请者ID查找邀请
     */
    @Select("SELECT * FROM team_invitations WHERE invitee_id = #{inviteeId} AND status = 'PENDING'")
    List<TeamInvitation> findPendingByInviteeId(@Param("inviteeId") Long inviteeId);
    
    /**
     * 根据队伍ID查找邀请
     */
    @Select("SELECT * FROM team_invitations WHERE team_id = #{teamId}")
    List<TeamInvitation> findByTeamId(@Param("teamId") Long teamId);
    
    /**
     * 检查是否有待处理的邀请
     */
    @Select("SELECT COUNT(*) FROM team_invitations " +
            "WHERE team_id = #{teamId} AND invitee_id = #{inviteeId} AND status = 'PENDING'")
    int countPendingInvitation(@Param("teamId") Long teamId, @Param("inviteeId") Long inviteeId);
}
