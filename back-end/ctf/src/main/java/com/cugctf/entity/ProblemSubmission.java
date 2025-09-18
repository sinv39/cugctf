package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 题目提交实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("problem_submissions")
public class ProblemSubmission extends BaseEntity {
    
    @TableField("problem_id")
    private Long problemId;
    
    @TableField("team_id")
    private Long teamId;
    
    @TableField("submitted_by")
    private Long submittedBy;
    
    @TableField("answer")
    private String answer;
    
    @TableField("is_correct")
    private Boolean isCorrect;
    
    @TableField("score")
    private Integer score;
    
    @TableField("submitted_at")
    private LocalDateTime submittedAt;
}
