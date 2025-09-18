package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.ContainerStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 训练容器实例实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("practice_container_instances")
public class PracticeContainerInstance extends BaseEntity {
    
    @TableField("problem_id")
    private Long problemId;
    
    @TableField("user_id")
    private Long userId;
    
    @TableField("container_id")
    private String containerId;
    
    @TableField("status")
    private ContainerStatus status;
    
    @TableField("access_url")
    private String accessUrl;
}
