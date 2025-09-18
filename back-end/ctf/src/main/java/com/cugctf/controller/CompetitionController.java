package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.entity.User;
import com.cugctf.service.CompetitionService;
import com.cugctf.service.ProblemService;
import com.cugctf.service.ContainerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 比赛相关控制器
 */
@RestController
@RequestMapping("/competition")
@RequiredArgsConstructor
@Slf4j
public class CompetitionController {

    private final CompetitionService competitionService;
    private final ProblemService problemService;
    private final ContainerService containerService;

    /**
     * 获取可参加的比赛列表（学生）
     */
    @GetMapping("/available")
    public Result<List<Map<String, Object>>> getAvailableCompetitions() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        List<Map<String, Object>> competitions = competitionService.getAvailableCompetitions(user.getId());
        return Result.success("获取成功", competitions);
    }

    /**
     * 报名比赛
     */
    @PostMapping("/{competitionId}/register")
    public Result<Void> registerCompetition(@PathVariable Long competitionId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        competitionService.registerCompetition(competitionId, user.getId());
        return Result.success("报名成功", null);
    }

    /**
     * 获取比赛题目列表
     */
    @GetMapping("/{competitionId}/problems")
    public Result<List<Map<String, Object>>> getCompetitionProblems(@PathVariable Long competitionId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        List<Map<String, Object>> problems = problemService.getCompetitionProblems(competitionId, user.getId());
        return Result.success("获取成功", problems);
    }

    /**
     * 获取题目详情
     */
    @GetMapping("/{competitionId}/problems/{problemId}")
    public Result<Map<String, Object>> getProblemDetail(@PathVariable Long competitionId, 
                                                        @PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> problem = problemService.getProblemDetail(competitionId, problemId, user.getId());
        return Result.success("获取成功", problem);
    }

    /**
     * 启动容器（动态题）
     */
    @PostMapping("/{competitionId}/problems/{problemId}/start-container")
    public Result<Map<String, String>> startContainer(@PathVariable Long competitionId, 
                                                      @PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, String> result = containerService.startCompetitionContainer(competitionId, problemId, user.getId());
        return Result.success("容器启动中", result);
    }

    /**
     * 获取容器状态
     */
    @GetMapping("/{competitionId}/problems/{problemId}/container-status")
    public Result<Map<String, Object>> getContainerStatus(@PathVariable Long competitionId, 
                                                          @PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> status = containerService.getCompetitionContainerStatus(competitionId, problemId, user.getId());
        return Result.success("获取成功", status);
    }

    /**
     * 提交答案
     */
    @PostMapping("/{competitionId}/problems/{problemId}/submit")
    public Result<Map<String, Object>> submitAnswer(@PathVariable Long competitionId, 
                                                    @PathVariable Long problemId,
                                                    @RequestBody Map<String, String> request) {
        String answer = request.get("answer");
        if (answer == null || answer.trim().isEmpty()) {
            return Result.error("答案不能为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> result = problemService.submitCompetitionAnswer(competitionId, problemId, user.getId(), answer);
        return Result.success(result.get("isCorrect").equals(true) ? "答案正确" : "答案错误", result);
    }

    /**
     * 获取排行榜
     */
    @GetMapping("/{competitionId}/leaderboard")
    public Result<List<Map<String, Object>>> getLeaderboard(@PathVariable Long competitionId) {
        List<Map<String, Object>> leaderboard = competitionService.getLeaderboard(competitionId);
        return Result.success("获取成功", leaderboard);
    }

    /**
     * 获取比赛公告
     */
    @GetMapping("/{competitionId}/announcements")
    public Result<List<Map<String, Object>>> getCompetitionAnnouncements(@PathVariable Long competitionId) {
        List<Map<String, Object>> announcements = competitionService.getCompetitionAnnouncements(competitionId);
        return Result.success("获取成功", announcements);
    }
}
