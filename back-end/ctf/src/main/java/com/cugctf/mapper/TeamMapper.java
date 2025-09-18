package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.Team;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 队伍数据访问层
 */
@Mapper
public interface TeamMapper extends BaseMapper<Team> {
    
    /**
     * 根据队长ID查找队伍
     */
    @Select("SELECT * FROM teams WHERE captain_id = #{captainId} AND status = 'ACTIVE'")
    Team findByCaptainId(@Param("captainId") Long captainId);
    
    /**
     * 根据用户ID查找用户所在的队伍
     */
    @Select("SELECT t.* FROM teams t " +
            "INNER JOIN team_members tm ON t.id = tm.team_id " +
            "WHERE tm.user_id = #{userId} AND t.status = 'ACTIVE'")
    List<Team> findByUserId(@Param("userId") Long userId);
}
