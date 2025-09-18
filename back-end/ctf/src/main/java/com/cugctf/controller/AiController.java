package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.entity.User;
import com.cugctf.service.AiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AI助手控制器
 */
@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
@Slf4j
public class AiController {

    private final AiService aiService;

    /**
     * 获取AI助手解答
     */
    @PostMapping("/assist")
    public Result<Map<String, Object>> getAiAssist(@RequestBody Map<String, Object> request) {
        Long problemId = ((Number) request.get("problemId")).longValue();
        String question = (String) request.get("question");
        
        if (question == null || question.trim().isEmpty()) {
            return Result.error("问题不能为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, Object> result = aiService.getAiAssist(problemId, question, user.getId());
        return Result.success("获取成功", result);
    }
}
