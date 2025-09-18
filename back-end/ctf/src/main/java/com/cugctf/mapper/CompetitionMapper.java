package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.Competition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 比赛数据访问层
 */
@Mapper
public interface CompetitionMapper extends BaseMapper<Competition> {
    
    /**
     * 查找进行中的比赛
     */
    @Select("SELECT * FROM competitions WHERE status = 'ONGOING' AND start_time <= #{now} AND end_time >= #{now}")
    List<Competition> findOngoingCompetitions(@Param("now") LocalDateTime now);
    
    /**
     * 查找即将开始的比赛
     */
    @Select("SELECT * FROM competitions WHERE status = 'UPCOMING' AND start_time > #{now}")
    List<Competition> findUpcomingCompetitions(@Param("now") LocalDateTime now);
    
    /**
     * 查找已结束的比赛
     */
    @Select("SELECT * FROM competitions WHERE status = 'FINISHED' OR end_time < #{now}")
    List<Competition> findFinishedCompetitions(@Param("now") LocalDateTime now);
}
