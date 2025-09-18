package com.cugctf.service;

import com.cugctf.entity.Message;
import java.util.List;
import java.util.Map;

/**
 * 消息服务接口
 */
public interface MessageService {
    
    /**
     * 获取用户消息列表
     */
    List<Message> getUserMessages(Long userId);
    
    /**
     * 标记消息为已读
     */
    void markAsRead(Long messageId, Long userId);
    
    /**
     * 发送消息
     */
    void sendMessage(Long senderId, Long receiverId, String type, String title, String content, Long relatedId);
}
