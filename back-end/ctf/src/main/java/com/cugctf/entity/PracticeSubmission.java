package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 训练提交记录实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("practice_submissions")
public class PracticeSubmission extends BaseEntity {
    
    @TableField("problem_id")
    private Long problemId;
    
    @TableField("user_id")
    private Long userId;
    
    @TableField("answer")
    private String answer;
    
    @TableField("is_correct")
    private Boolean isCorrect;
    
    @TableField("submitted_at")
    private LocalDateTime submittedAt;
}
