package com.cugctf.service;

import java.util.Map;

/**
 * 容器服务接口
 */
public interface ContainerService {
    
    /**
     * 启动比赛容器
     */
    Map<String, String> startCompetitionContainer(Long competitionId, Long problemId, Long userId);
    
    /**
     * 获取比赛容器状态
     */
    Map<String, Object> getCompetitionContainerStatus(Long competitionId, Long problemId, Long userId);
    
    /**
     * 启动训练容器
     */
    Map<String, String> startPracticeContainer(Long problemId, Long userId);
    
    /**
     * 获取训练容器状态
     */
    Map<String, Object> getPracticeContainerStatus(Long problemId, Long userId);
    
    /**
     * 停止容器
     */
    void stopContainer(String containerId);
    
    /**
     * 清理过期容器
     */
    void cleanupExpiredContainers();
}
