package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.PracticeSubmission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 训练提交记录数据访问层
 */
@Mapper
public interface PracticeSubmissionMapper extends BaseMapper<PracticeSubmission> {
    
    /**
     * 根据用户ID查找提交记录
     */
    @Select("SELECT * FROM practice_submissions WHERE user_id = #{userId}")
    List<PracticeSubmission> findByUserId(@Param("userId") Long userId);
    
    /**
     * 根据题目ID查找提交记录
     */
    @Select("SELECT * FROM practice_submissions WHERE problem_id = #{problemId}")
    List<PracticeSubmission> findByProblemId(@Param("problemId") Long problemId);
    
    /**
     * 根据用户和题目查找提交记录
     */
    @Select("SELECT * FROM practice_submissions WHERE user_id = #{userId} AND problem_id = #{problemId}")
    PracticeSubmission findByUserIdAndProblemId(@Param("userId") Long userId, @Param("problemId") Long problemId);
    
    /**
     * 统计用户正确提交数量
     */
    @Select("SELECT COUNT(*) FROM practice_submissions WHERE user_id = #{userId} AND is_correct = true")
    int countCorrectSubmissionsByUserId(@Param("userId") Long userId);
}
