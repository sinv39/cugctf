package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AI助手交互记录实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ai_interactions")
public class AiInteraction extends BaseEntity {
    
    @TableField("user_id")
    private Long userId;
    
    @TableField("problem_id")
    private Long problemId;
    
    @TableField("practice_problem_id")
    private Long practiceProblemId;
    
    @TableField("question")
    private String question;
    
    @TableField("answer")
    private String answer;
    
    @TableField("hints")
    private String hints; // JSON格式存储
}
