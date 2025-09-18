package com.cugctf.service;

import com.cugctf.entity.RefreshToken;

/**
 * 刷新令牌服务接口
 */
public interface RefreshTokenService {

    /**
     * 创建刷新令牌
     */
    String createRefreshToken(Long userId);

    /**
     * 验证刷新令牌
     */
    RefreshToken validateRefreshToken(String token);

    /**
     * 删除刷新令牌
     */
    void deleteRefreshToken(String token);

    /**
     * 删除用户所有刷新令牌
     */
    void deleteAllRefreshTokensByUserId(Long userId);

    /**
     * 清理过期令牌
     */
    void cleanExpiredTokens();
}
