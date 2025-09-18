package com.cugctf.vo;

import lombok.Data;

/**
 * 排行榜视图对象
 * 用于前端展示排行榜信息
 */
@Data
public class LeaderboardVO {
    
    /**
     * 排名
     */
    private Integer rank;
    
    /**
     * 队伍ID
     */
    private Long teamId;
    
    /**
     * 队伍名称
     */
    private String teamName;
    
    /**
     * 总分数
     */
    private Integer score;
    
    /**
     * 解题数量
     */
    private Integer solvedCount;
}
