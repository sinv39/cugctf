package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.Problem;
import com.cugctf.enums.ProblemCategory;
import com.cugctf.enums.ProblemDifficulty;
import com.cugctf.enums.ProblemType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 题目数据访问层
 */
@Mapper
public interface ProblemMapper extends BaseMapper<Problem> {
    
    /**
     * 根据比赛ID查找题目
     */
    @Select("SELECT * FROM problems WHERE competition_id = #{competitionId} AND is_open = true")
    List<Problem> findByCompetitionId(@Param("competitionId") Long competitionId);
    
    /**
     * 根据类型查找题目
     */
    @Select("SELECT * FROM problems WHERE type = #{type} AND is_open = true")
    List<Problem> findByType(@Param("type") ProblemType type);
    
    /**
     * 根据分类查找题目
     */
    @Select("SELECT * FROM problems WHERE category = #{category} AND is_open = true")
    List<Problem> findByCategory(@Param("category") ProblemCategory category);
    
    /**
     * 根据难度查找题目
     */
    @Select("SELECT * FROM problems WHERE difficulty = #{difficulty} AND is_open = true")
    List<Problem> findByDifficulty(@Param("difficulty") ProblemDifficulty difficulty);
}
