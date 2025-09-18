package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.entity.User;
import com.cugctf.enums.CompetitionStatus;
import com.cugctf.service.CompetitionService;
import com.cugctf.service.ProblemService;
import com.cugctf.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 管理员控制器
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {

    private final CompetitionService competitionService;
    private final ProblemService problemService;
    private final UserService userService;

    /**
     * 获取比赛列表（管理员）
     */
    @GetMapping("/competitions")
    public Result<List<Map<String, Object>>> getCompetitionList(@RequestParam(required = false) CompetitionStatus status) {
        List<Map<String, Object>> competitions = competitionService.getCompetitionList(status);
        return Result.success("获取成功", competitions);
    }

    /**
     * 创建比赛
     */
    @PostMapping("/competitions")
    public Result<Map<String, Long>> createCompetition(@RequestBody Map<String, String> request) {
        String name = request.get("name");
        String description = request.get("description");
        String startTime = request.get("startTime");
        String endTime = request.get("endTime");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Long competitionId = competitionService.createCompetition(name, description, startTime, endTime, user.getId());
        return Result.success("比赛创建成功", Map.of("id", competitionId));
    }

    /**
     * 开始比赛
     */
    @PostMapping("/competitions/{competitionId}/start")
    public Result<Void> startCompetition(@PathVariable Long competitionId) {
        competitionService.startCompetition(competitionId);
        return Result.success("比赛开始成功", null);
    }

    /**
     * 结束比赛
     */
    @PostMapping("/competitions/{competitionId}/end")
    public Result<Void> endCompetition(@PathVariable Long competitionId) {
        competitionService.endCompetition(competitionId);
        return Result.success("比赛结束成功", null);
    }

    /**
     * 创建题目
     */
    @PostMapping("/competitions/{competitionId}/problems")
    public Result<Map<String, Long>> createProblem(@PathVariable Long competitionId, 
                                                   @RequestBody Map<String, Object> request) {
        String name = (String) request.get("name");
        String description = (String) request.get("description");
        String type = (String) request.get("type");
        String category = (String) request.get("category");
        String difficulty = (String) request.get("difficulty");
        Integer maxScore = (Integer) request.get("maxScore");
        Integer minScore = (Integer) request.get("minScore");
        Double decayFactor = ((Number) request.get("decayFactor")).doubleValue();
        String flag = (String) request.get("flag");
        String file = (String) request.get("file");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Long problemId = problemService.createProblem(competitionId, name, description, type, 
                category, difficulty, maxScore, minScore, decayFactor, flag, file, user.getId());
        return Result.success("题目创建成功", Map.of("id", problemId));
    }

    /**
     * 删除题目
     */
    @DeleteMapping("/competitions/{competitionId}/problems/{problemId}")
    public Result<Void> deleteProblem(@PathVariable Long competitionId, @PathVariable Long problemId) {
        problemService.deleteProblem(competitionId, problemId);
        return Result.success("题目删除成功", null);
    }

    /**
     * 开放题目
     */
    @PostMapping("/competitions/{competitionId}/problems/{problemId}/open")
    public Result<Void> openProblem(@PathVariable Long competitionId, @PathVariable Long problemId) {
        problemService.openProblem(competitionId, problemId);
        return Result.success("题目开放成功", null);
    }

    /**
     * 发布公告
     */
    @PostMapping("/competitions/{competitionId}/announcements")
    public Result<Map<String, Long>> publishAnnouncement(@PathVariable Long competitionId, 
                                                        @RequestBody Map<String, String> request) {
        String title = request.get("title");
        String content = request.get("content");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Long announcementId = competitionService.publishAnnouncement(competitionId, title, content, user.getId());
        return Result.success("公告发布成功", Map.of("id", announcementId));
    }

    /**
     * 获取用户列表
     */
    @GetMapping("/users")
    public Result<List<Map<String, Object>>> getUserList() {
        List<Map<String, Object>> users = userService.getAdminUserList();
        return Result.success("获取成功", users);
    }

    /**
     * 封禁用户
     */
    @PostMapping("/users/{userId}/ban")
    public Result<Void> banUser(@PathVariable Long userId) {
        userService.banUser(userId);
        return Result.success("用户封禁成功", null);
    }

    /**
     * 解封用户
     */
    @PostMapping("/users/{userId}/unban")
    public Result<Void> unbanUser(@PathVariable Long userId) {
        userService.unbanUser(userId);
        return Result.success("用户解封成功", null);
    }

    /**
     * 获取训练题目列表（管理员）
     */
    @GetMapping("/practice/problems")
    public Result<List<Map<String, Object>>> getAdminPracticeProblems() {
        List<Map<String, Object>> problems = problemService.getAdminPracticeProblems();
        return Result.success("获取成功", problems);
    }

    /**
     * 创建训练题目
     */
    @PostMapping("/practice/problems")
    public Result<Map<String, Long>> createPracticeProblem(@RequestBody Map<String, Object> request) {
        String name = (String) request.get("name");
        String description = (String) request.get("description");
        String type = (String) request.get("type");
        String category = (String) request.get("category");
        String difficulty = (String) request.get("difficulty");
        String flag = (String) request.get("flag");
        String file = (String) request.get("file");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Long problemId = problemService.createPracticeProblem(name, description, type, 
                category, difficulty, flag, file, user.getId());
        return Result.success("训练题目创建成功", Map.of("id", problemId));
    }

    /**
     * 删除训练题目
     */
    @DeleteMapping("/practice/problems/{problemId}")
    public Result<Void> deletePracticeProblem(@PathVariable Long problemId) {
        problemService.deletePracticeProblem(problemId);
        return Result.success("训练题目删除成功", null);
    }
}
