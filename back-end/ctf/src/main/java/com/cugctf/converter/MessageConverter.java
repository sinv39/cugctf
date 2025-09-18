package com.cugctf.converter;

import com.cugctf.entity.Message;
import com.cugctf.vo.MessageVO;
import org.springframework.stereotype.Component;

/**
 * 消息转换器
 * 负责Entity、DTO、VO之间的转换
 */
@Component
public class MessageConverter {
    
    /**
     * Entity转VO
     */
    public MessageVO toVO(Message message) {
        if (message == null) {
            return null;
        }
        
        MessageVO vo = new MessageVO();
        vo.setId(message.getId());
        vo.setSenderId(message.getSenderId());
        vo.setType(message.getType().name());
        vo.setTitle(message.getTitle());
        vo.setContent(message.getContent());
        vo.setIsRead(message.getIsRead());
        vo.setRelatedId(message.getRelatedId());
        vo.setCreatedAt(message.getCreatedAt());
        return vo;
    }
    
    /**
     * Entity转VO（包含发送者信息）
     */
    public MessageVO toVOWithSender(Message message, String senderName) {
        MessageVO vo = toVO(message);
        if (vo != null) {
            vo.setSenderName(senderName);
        }
        return vo;
    }
}
