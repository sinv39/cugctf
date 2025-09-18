package com.cugctf.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 队伍视图对象
 * 用于前端展示队伍信息
 */
@Data
public class TeamVO {
    
    /**
     * 队伍ID
     */
    private Long id;
    
    /**
     * 队伍名称
     */
    private String name;
    
    /**
     * 队长ID
     */
    private Long captainId;
    
    /**
     * 队长姓名
     */
    private String captainName;
    
    /**
     * 队伍状态
     */
    private String status;
    
    /**
     * 解散时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dissolvedAt;
    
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
    
    /**
     * 队伍成员列表
     */
    private List<TeamMemberVO> members;
}
