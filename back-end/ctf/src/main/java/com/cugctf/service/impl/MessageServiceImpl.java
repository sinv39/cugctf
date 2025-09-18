package com.cugctf.service.impl;

import com.cugctf.entity.Message;
import com.cugctf.enums.MessageType;
import com.cugctf.mapper.MessageMapper;
import com.cugctf.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 消息服务实现类
 */
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageMapper messageMapper;

    @Override
    public List<Message> getUserMessages(Long userId) {
        return messageMapper.findByReceiverId(userId);
    }

    @Override
    @Transactional
    public void markAsRead(Long messageId, Long userId) {
        Message message = messageMapper.selectById(messageId);
        if (message != null && message.getReceiverId().equals(userId)) {
            message.setIsRead(true);
            messageMapper.updateById(message);
        }
    }

    @Override
    @Transactional
    public void sendMessage(Long senderId, Long receiverId, String type, String title, String content, Long relatedId) {
        Message message = new Message();
        message.setSenderId(senderId);
        message.setReceiverId(receiverId);
        message.setType(MessageType.valueOf(type));
        message.setTitle(title);
        message.setContent(content);
        message.setRelatedId(relatedId);
        message.setIsRead(false);
        
        messageMapper.insert(message);
    }
}
