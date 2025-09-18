package com.cugctf.service;

import java.util.List;
import java.util.Map;

/**
 * AI助手服务接口
 */
public interface AiService {
    
    /**
     * 获取AI助手解答
     */
    Map<String, Object> getAiAssist(Long problemId, String question, Long userId);
}
