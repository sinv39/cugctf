package com.cugctf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cugctf.entity.Competition;
import com.cugctf.entity.CompetitionRegistration;
import com.cugctf.entity.CompetitionAnnouncement;
import com.cugctf.enums.CompetitionStatus;

import java.util.List;
import java.util.Map;

/**
 * 比赛服务接口
 */
public interface CompetitionService extends IService<Competition> {
    
    /**
     * 获取可参加的比赛列表（学生）
     */
    List<Map<String, Object>> getAvailableCompetitions(Long userId);
    
    /**
     * 报名比赛
     */
    void registerCompetition(Long competitionId, Long userId);
    
    /**
     * 获取排行榜
     */
    List<Map<String, Object>> getLeaderboard(Long competitionId);
    
    /**
     * 获取比赛公告
     */
    List<Map<String, Object>> getCompetitionAnnouncements(Long competitionId);
    
    /**
     * 创建比赛
     */
    Long createCompetition(String name, String description, String startTime, String endTime, Long createdBy);
    
    /**
     * 开始比赛
     */
    void startCompetition(Long competitionId);
    
    /**
     * 结束比赛
     */
    void endCompetition(Long competitionId);
    
    /**
     * 获取比赛列表（管理员）
     */
    List<Map<String, Object>> getCompetitionList(CompetitionStatus status);
    
    /**
     * 发布公告
     */
    Long publishAnnouncement(Long competitionId, String title, String content, Long createdBy);
}
