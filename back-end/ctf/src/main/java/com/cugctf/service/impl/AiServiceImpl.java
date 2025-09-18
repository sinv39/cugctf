package com.cugctf.service.impl;

import com.cugctf.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * AI助手服务实现类
 */
@Service
@RequiredArgsConstructor
public class AiServiceImpl implements AiService {

    @Override
    public Map<String, Object> getAiAssist(Long problemId, String question, Long userId) {
        // TODO: 实现AI助手解答逻辑
        // 这里可以集成真实的AI服务，如OpenAI、Claude等
        
        // 简单的模拟回答
        String answer = "这是一道CTF题目，建议您从题目描述入手，仔细分析题目给出的线索。";
        List<String> hints = List.of("提示1：注意题目中的关键词", "提示2：尝试不同的解题思路");
        
        return Map.of(
            "answer", answer,
            "hints", hints
        );
    }
}
