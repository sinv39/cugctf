package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 比赛公告实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("competition_announcements")
public class CompetitionAnnouncement extends BaseEntity {
    
    @TableField("competition_id")
    private Long competitionId;
    
    @TableField("title")
    private String title;
    
    @TableField("content")
    private String content;
    
    @TableField("created_by")
    private Long createdBy;
}
