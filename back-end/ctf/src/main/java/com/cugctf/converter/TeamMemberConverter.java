package com.cugctf.converter;

import com.cugctf.entity.TeamMember;
import com.cugctf.entity.User;
import com.cugctf.vo.TeamMemberVO;
import org.springframework.stereotype.Component;

/**
 * 队伍成员转换器
 * 负责Entity、DTO、VO之间的转换
 */
@Component
public class TeamMemberConverter {
    
    /**
     * Entity转VO
     */
    public TeamMemberVO toVO(TeamMember teamMember) {
        if (teamMember == null) {
            return null;
        }
        
        TeamMemberVO vo = new TeamMemberVO();
        vo.setId(teamMember.getId());
        vo.setUserId(teamMember.getUserId());
        vo.setRole(teamMember.getRole().name());
        vo.setJoinedAt(teamMember.getJoinedAt());
        return vo;
    }
    
    /**
     * Entity转VO（包含用户信息）
     */
    public TeamMemberVO toVOWithUser(TeamMember teamMember, User user) {
        TeamMemberVO vo = toVO(teamMember);
        if (vo != null && user != null) {
            vo.setUsername(user.getUsername());
            vo.setAvatar(user.getAvatar());
        }
        return vo;
    }
}
