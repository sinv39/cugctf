package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.PracticeProblem;
import com.cugctf.enums.ProblemCategory;
import com.cugctf.enums.ProblemDifficulty;
import com.cugctf.enums.ProblemType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 训练题目数据访问层
 */
@Mapper
public interface PracticeProblemMapper extends BaseMapper<PracticeProblem> {
    
    /**
     * 查找公开的训练题目
     */
    @Select("SELECT * FROM practice_problems WHERE is_public = true")
    List<PracticeProblem> findPublicProblems();
    
    /**
     * 根据类型查找训练题目
     */
    @Select("SELECT * FROM practice_problems WHERE type = #{type} AND is_public = true")
    List<PracticeProblem> findByType(@Param("type") ProblemType type);
    
    /**
     * 根据分类查找训练题目
     */
    @Select("SELECT * FROM practice_problems WHERE category = #{category} AND is_public = true")
    List<PracticeProblem> findByCategory(@Param("category") ProblemCategory category);
    
    /**
     * 根据难度查找训练题目
     */
    @Select("SELECT * FROM practice_problems WHERE difficulty = #{difficulty} AND is_public = true")
    List<PracticeProblem> findByDifficulty(@Param("difficulty") ProblemDifficulty difficulty);
}
