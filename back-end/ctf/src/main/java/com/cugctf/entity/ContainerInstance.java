package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cugctf.enums.ContainerStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 容器实例实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("container_instances")
public class ContainerInstance extends BaseEntity {
    
    @TableField("problem_id")
    private Long problemId;
    
    @TableField("team_id")
    private Long teamId;
    
    @TableField("container_id")
    private String containerId;
    
    @TableField("status")
    private ContainerStatus status;
    
    @TableField("access_url")
    private String accessUrl;
}
