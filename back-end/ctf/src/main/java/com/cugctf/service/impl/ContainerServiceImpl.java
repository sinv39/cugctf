package com.cugctf.service.impl;

import com.cugctf.service.ContainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 容器服务实现类
 */
@Service
@RequiredArgsConstructor
public class ContainerServiceImpl implements ContainerService {

    @Override
    public Map<String, String> startCompetitionContainer(Long competitionId, Long problemId, Long userId) {
        // TODO: 实现启动比赛容器逻辑
        return Map.of("status", "STARTING");
    }

    @Override
    public Map<String, Object> getCompetitionContainerStatus(Long competitionId, Long problemId, Long userId) {
        // TODO: 实现获取比赛容器状态逻辑
        return Map.of("status", "STOPPED", "accessUrl", null);
    }

    @Override
    public Map<String, String> startPracticeContainer(Long problemId, Long userId) {
        // TODO: 实现启动训练容器逻辑
        return Map.of("status", "STARTING");
    }

    @Override
    public Map<String, Object> getPracticeContainerStatus(Long problemId, Long userId) {
        // TODO: 实现获取训练容器状态逻辑
        return Map.of("status", "STOPPED", "accessUrl", null);
    }

    @Override
    public void stopContainer(String containerId) {
        // TODO: 实现停止容器逻辑
    }

    @Override
    public void cleanupExpiredContainers() {
        // TODO: 实现清理过期容器逻辑
    }
}
