package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.TeamMember;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 队伍成员数据访问层
 */
@Mapper
public interface TeamMemberMapper extends BaseMapper<TeamMember> {
    
    /**
     * 根据队伍ID查找成员
     */
    @Select("SELECT * FROM team_members WHERE team_id = #{teamId}")
    List<TeamMember> findByTeamId(@Param("teamId") Long teamId);
    
    /**
     * 根据用户ID查找成员关系
     */
    @Select("SELECT * FROM team_members WHERE user_id = #{userId}")
    List<TeamMember> findByUserId(@Param("userId") Long userId);
    
    /**
     * 检查用户是否在队伍中
     */
    @Select("SELECT COUNT(*) FROM team_members tm " +
            "INNER JOIN teams t ON tm.team_id = t.id " +
            "WHERE tm.user_id = #{userId} AND t.status = 'ACTIVE'")
    int countByUserId(@Param("userId") Long userId);
}
