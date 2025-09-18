package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.entity.User;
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
 * 训练页面控制器
 */
@RestController
@RequestMapping("/practice")
@RequiredArgsConstructor
@Slf4j
public class PracticeController {

    private final ProblemService problemService;
    private final ContainerService containerService;

    /**
     * 获取训练题目列表
     */
    @GetMapping("/problems")
    public Result<List<Map<String, Object>>> getPracticeProblems(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        List<Map<String, Object>> problems = problemService.getPracticeProblems(category, difficulty, user.getId());
        return Result.success("获取成功", problems);
    }

    /**
     * 获取训练题目详情
     */
    @GetMapping("/problems/{problemId}")
    public Result<Map<String, Object>> getPracticeProblemDetail(@PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> problem = problemService.getPracticeProblemDetail(problemId, user.getId());
        return Result.success("获取成功", problem);
    }

    /**
     * 启动训练容器（动态题）
     */
    @PostMapping("/problems/{problemId}/start-container")
    public Result<Map<String, String>> startPracticeContainer(@PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, String> result = containerService.startPracticeContainer(problemId, user.getId());
        return Result.success("容器启动中", result);
    }

    /**
     * 获取训练容器状态
     */
    @GetMapping("/problems/{problemId}/container-status")
    public Result<Map<String, Object>> getPracticeContainerStatus(@PathVariable Long problemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> status = containerService.getPracticeContainerStatus(problemId, user.getId());
        return Result.success("获取成功", status);
    }

    /**
     * 提交训练答案
     */
    @PostMapping("/problems/{problemId}/submit")
    public Result<Map<String, Object>> submitPracticeAnswer(@PathVariable Long problemId,
                                                           @RequestBody Map<String, String> request) {
        String answer = request.get("answer");
        if (answer == null || answer.trim().isEmpty()) {
            return Result.error("答案不能为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> result = problemService.submitPracticeAnswer(problemId, user.getId(), answer);
        return Result.success(result.get("isCorrect").equals(true) ? "答案正确" : "答案错误", result);
    }

    /**
     * 获取训练记录
     */
    @GetMapping("/submissions")
    public Result<List<Map<String, Object>>> getPracticeSubmissions() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        List<Map<String, Object>> submissions = problemService.getPracticeSubmissions(user.getId());
        return Result.success("获取成功", submissions);
    }
}
