package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.MessageType;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 消息实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("messages")
public class Message extends BaseEntity {
    
    @TableField("sender_id")
    private Long senderId;
    
    @TableField("receiver_id")
    private Long receiverId;
    
    @TableField("type")
    private MessageType type;
    
    @TableField("title")
    private String title;
    
    @TableField("content")
    private String content;
    
    @TableField("is_read")
    private Boolean isRead;
    
    @TableField("related_id")
    private Long relatedId;
}
