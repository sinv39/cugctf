package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.ProblemCategory;
import com.cugctf.enums.ProblemDifficulty;
import com.cugctf.enums.ProblemType;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 训练题目实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("practice_problems")
public class PracticeProblem extends BaseEntity {
    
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
    
    @TableField("flag")
    private String flag;
    
    @TableField("file_path")
    private String filePath;
    
    @TableField("docker_image")
    private String dockerImage;
    
    @TableField("is_public")
    private Boolean isPublic;
    
    @TableField("created_by")
    private Long createdBy;
}
