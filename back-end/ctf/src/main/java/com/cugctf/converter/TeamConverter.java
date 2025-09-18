package com.cugctf.converter;

import com.cugctf.entity.Team;
import com.cugctf.entity.TeamMember;
import com.cugctf.vo.TeamVO;
import com.cugctf.vo.TeamMemberVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 队伍转换器
 * 负责Entity、DTO、VO之间的转换
 */
@Component
public class TeamConverter {
    
    @Autowired
    private TeamMemberConverter teamMemberConverter;
    
    /**
     * Entity转VO
     */
    public TeamVO toVO(Team team) {
        if (team == null) {
            return null;
        }
        
        TeamVO vo = new TeamVO();
        vo.setId(team.getId());
        vo.setName(team.getName());
        vo.setCaptainId(team.getCaptainId());
        vo.setStatus(team.getStatus().name());
        vo.setDissolvedAt(team.getDissolvedAt());
        vo.setCreatedAt(team.getCreatedAt());
        vo.setUpdatedAt(team.getUpdatedAt());
        return vo;
    }
    
    /**
     * Entity转VO（包含成员信息）
     */
    public TeamVO toVOWithMembers(Team team, List<TeamMember> members) {
        TeamVO vo = toVO(team);
        if (vo != null && members != null) {
            List<TeamMemberVO> memberVOs = members.stream()
                    .map(teamMemberConverter::toVO)
                    .collect(Collectors.toList());
            vo.setMembers(memberVOs);
        }
        return vo;
    }
}
