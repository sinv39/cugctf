package com.cugctf.service.impl;

import com.cugctf.entity.RefreshToken;
import com.cugctf.mapper.RefreshTokenMapper;
import com.cugctf.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 刷新令牌服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenMapper refreshTokenMapper;
    
    // 刷新令牌过期时间：30天
    private static final int REFRESH_TOKEN_EXPIRE_DAYS = 30;

    @Override
    @Transactional
    public String createRefreshToken(Long userId) {
        try {
            // 删除用户现有的刷新令牌
            deleteAllRefreshTokensByUserId(userId);
            
            // 生成新的刷新令牌
            String token = UUID.randomUUID().toString();
            LocalDateTime expiresAt = LocalDateTime.now().plusDays(REFRESH_TOKEN_EXPIRE_DAYS);
            
            // 保存到数据库
            RefreshToken refreshToken = new RefreshToken();
            refreshToken.setUserId(userId);
            refreshToken.setToken(token);
            refreshToken.setExpiresAt(expiresAt);
            
            refreshTokenMapper.insert(refreshToken);
            
            log.info("创建刷新令牌成功，用户ID: {}", userId);
            return token;
            
        } catch (Exception e) {
            log.error("创建刷新令牌失败: {}", e.getMessage(), e);
            throw new RuntimeException("创建刷新令牌失败", e);
        }
    }

    @Override
    public RefreshToken validateRefreshToken(String token) {
        try {
            RefreshToken refreshToken = refreshTokenMapper.findByToken(token);
            
            if (refreshToken == null) {
                log.warn("刷新令牌不存在: {}", token);
                return null;
            }
            
            if (refreshToken.getExpiresAt().isBefore(LocalDateTime.now())) {
                log.warn("刷新令牌已过期: {}", token);
                // 删除过期令牌
                refreshTokenMapper.deleteById(refreshToken.getId());
                return null;
            }
            
            return refreshToken;
            
        } catch (Exception e) {
            log.error("验证刷新令牌失败: {}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    @Transactional
    public void deleteRefreshToken(String token) {
        try {
            RefreshToken refreshToken = refreshTokenMapper.findByToken(token);
            if (refreshToken != null) {
                refreshTokenMapper.deleteById(refreshToken.getId());
                log.info("删除刷新令牌成功: {}", token);
            }
        } catch (Exception e) {
            log.error("删除刷新令牌失败: {}", e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void deleteAllRefreshTokensByUserId(Long userId) {
        try {
            refreshTokenMapper.deleteByUserId(userId);
            log.info("删除用户所有刷新令牌成功，用户ID: {}", userId);
        } catch (Exception e) {
            log.error("删除用户刷新令牌失败: {}", e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public void cleanExpiredTokens() {
        try {
            int deletedCount = refreshTokenMapper.deleteExpiredTokens(LocalDateTime.now());
            log.info("清理过期刷新令牌成功，删除数量: {}", deletedCount);
        } catch (Exception e) {
            log.error("清理过期刷新令牌失败: {}", e.getMessage(), e);
        }
    }
}
