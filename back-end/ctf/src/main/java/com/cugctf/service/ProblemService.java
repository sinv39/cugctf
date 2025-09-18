package com.cugctf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cugctf.entity.Problem;
import com.cugctf.entity.ProblemSubmission;

import java.util.List;
import java.util.Map;

/**
 * 题目服务接口
 */
public interface ProblemService extends IService<Problem> {
    
    /**
     * 获取比赛题目列表
     */
    List<Map<String, Object>> getCompetitionProblems(Long competitionId, Long userId);
    
    /**
     * 获取题目详情
     */
    Map<String, Object> getProblemDetail(Long competitionId, Long problemId, Long userId);
    
    /**
     * 提交比赛答案
     */
    Map<String, Object> submitCompetitionAnswer(Long competitionId, Long problemId, Long userId, String answer);
    
    /**
     * 创建题目
     */
    Long createProblem(Long competitionId, String name, String description, String type, 
                      String category, String difficulty, Integer maxScore, Integer minScore, 
                      Double decayFactor, String flag, String fileContent, Long createdBy);
    
    /**
     * 删除题目
     */
    void deleteProblem(Long competitionId, Long problemId);
    
    /**
     * 开放题目
     */
    void openProblem(Long competitionId, Long problemId);
    
    /**
     * 获取训练题目列表
     */
    List<Map<String, Object>> getPracticeProblems(String category, String difficulty, Long userId);
    
    /**
     * 获取训练题目详情
     */
    Map<String, Object> getPracticeProblemDetail(Long problemId, Long userId);
    
    /**
     * 提交训练答案
     */
    Map<String, Object> submitPracticeAnswer(Long problemId, Long userId, String answer);
    
    /**
     * 获取训练记录
     */
    List<Map<String, Object>> getPracticeSubmissions(Long userId);
    
    /**
     * 创建训练题目
     */
    Long createPracticeProblem(String name, String description, String type, 
                              String category, String difficulty, String flag, 
                              String fileContent, Long createdBy);
    
    /**
     * 获取训练题目列表（管理员）
     */
    List<Map<String, Object>> getAdminPracticeProblems();
    
    /**
     * 删除训练题目
     */
    void deletePracticeProblem(Long problemId);
}
