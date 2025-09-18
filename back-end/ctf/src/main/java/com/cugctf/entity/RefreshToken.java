package com.cugctf.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 刷新令牌实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("refresh_tokens")
public class RefreshToken extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 刷新令牌
     */
    private String token;

    /**
     * 过期时间
     */
    private LocalDateTime expiresAt;
}
