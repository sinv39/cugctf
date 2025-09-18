package com.cugctf.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 题目视图对象
 * 用于前端展示题目信息
 */
@Data
public class ProblemVO {
    
    /**
     * 题目ID
     */
    private Long id;
    
    /**
     * 题目名称
     */
    private String name;
    
    /**
     * 题目描述
     */
    private String description;
    
    /**
     * 题目类型
     */
    private String type;
    
    /**
     * 题目分类
     */
    private String category;
    
    /**
     * 难度
     */
    private String difficulty;
    
    /**
     * 最大分数
     */
    private Integer maxScore;
    
    /**
     * 当前最大分数
     */
    private Integer currentMaxScore;
    
    /**
     * 是否开放
     */
    private Boolean isOpen;
    
    /**
     * 是否已解决
     */
    private Boolean isSolved;
    
    /**
     * 文件下载URL
     */
    private String fileUrl;
    
    /**
     * 容器状态（动态题）
     */
    private String containerStatus;
    
    /**
     * 访问URL（动态题）
     */
    private String accessUrl;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
