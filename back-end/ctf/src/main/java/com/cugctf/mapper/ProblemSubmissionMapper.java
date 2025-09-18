package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.ProblemSubmission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 题目提交数据访问层
 */
@Mapper
public interface ProblemSubmissionMapper extends BaseMapper<ProblemSubmission> {
    
    /**
     * 根据队伍ID查找提交记录
     */
    @Select("SELECT * FROM problem_submissions WHERE team_id = #{teamId}")
    List<ProblemSubmission> findByTeamId(@Param("teamId") Long teamId);
    
    /**
     * 根据题目ID查找提交记录
     */
    @Select("SELECT * FROM problem_submissions WHERE problem_id = #{problemId}")
    List<ProblemSubmission> findByProblemId(@Param("problemId") Long problemId);
    
    /**
     * 根据队伍和题目查找提交记录
     */
    @Select("SELECT * FROM problem_submissions WHERE team_id = #{teamId} AND problem_id = #{problemId}")
    ProblemSubmission findByTeamIdAndProblemId(@Param("teamId") Long teamId, @Param("problemId") Long problemId);
    
    /**
     * 统计队伍正确提交数量
     */
    @Select("SELECT COUNT(*) FROM problem_submissions WHERE team_id = #{teamId} AND is_correct = true")
    int countCorrectSubmissionsByTeamId(@Param("teamId") Long teamId);
    
    /**
     * 统计队伍总分
     */
    @Select("SELECT COALESCE(SUM(score), 0) FROM problem_submissions WHERE team_id = #{teamId} AND is_correct = true")
    int sumScoreByTeamId(@Param("teamId") Long teamId);
}
