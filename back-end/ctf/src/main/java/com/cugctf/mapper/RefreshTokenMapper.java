package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.RefreshToken;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Delete;

import java.time.LocalDateTime;

/**
 * 刷新令牌数据访问层
 */
@Mapper
public interface RefreshTokenMapper extends BaseMapper<RefreshToken> {

    /**
     * 根据令牌查找
     */
    @Select("SELECT * FROM refresh_tokens WHERE token = #{token}")
    RefreshToken findByToken(@Param("token") String token);

    /**
     * 根据用户ID查找
     */
    @Select("SELECT * FROM refresh_tokens WHERE user_id = #{userId}")
    RefreshToken findByUserId(@Param("userId") Long userId);

    /**
     * 删除过期令牌
     */
    @Delete("DELETE FROM refresh_tokens WHERE expires_at < #{now}")
    int deleteExpiredTokens(@Param("now") LocalDateTime now);

    /**
     * 删除用户的所有令牌
     */
    @Delete("DELETE FROM refresh_tokens WHERE user_id = #{userId}")
    int deleteByUserId(@Param("userId") Long userId);
}
