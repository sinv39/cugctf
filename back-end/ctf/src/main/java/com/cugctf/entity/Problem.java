package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.ProblemCategory;
import com.cugctf.enums.ProblemDifficulty;
import com.cugctf.enums.ProblemType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 题目实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("problems")
public class Problem extends BaseEntity {
    
    @TableField("competition_id")
    private Long competitionId;
    
    @TableField("name")
    private String name;
    
    @TableField("description")
    private String description;
    
    @TableField("type")
    private ProblemType type;
    
    @TableField("category")
    private ProblemCategory category;
    
    @TableField("difficulty")
    private ProblemDifficulty difficulty;
    
    @TableField("max_score")
    private Integer maxScore;
    
    @TableField("min_score")
    private Integer minScore;
    
    @TableField("current_max_score")
    private Integer currentMaxScore;
    
    @TableField("decay_factor")
    private BigDecimal decayFactor;
    
    @TableField("flag")
    private String flag;
    
    @TableField("file_path")
    private String filePath;
    
    @TableField("docker_image")
    private String dockerImage;
    
    @TableField("is_open")
    private Boolean isOpen;
}
