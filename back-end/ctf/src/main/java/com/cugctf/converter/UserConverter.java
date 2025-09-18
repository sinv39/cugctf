package com.cugctf.converter;

import com.cugctf.dto.LoginResponse;
import com.cugctf.entity.User;
import com.cugctf.vo.UserVO;
import org.springframework.stereotype.Component;

/**
 * 用户转换器
 * 负责Entity、DTO、VO之间的转换
 */
@Component
public class UserConverter {
    
    /**
     * Entity转VO
     */
    public UserVO toVO(User user) {
        if (user == null) {
            return null;
        }
        
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setEmail(user.getEmail());
        vo.setUsername(user.getUsername());
        vo.setAvatar(user.getAvatar());
        vo.setRoleKey(user.getRoleKey().name());
        vo.setStatus(user.getStatus().name());
        vo.setCreatedAt(user.getCreatedAt());
        vo.setUpdatedAt(user.getUpdatedAt());
        return vo;
    }
    
    /**
     * Entity转登录响应DTO
     */
    public LoginResponse toLoginResponse(User user, String token, String refreshToken) {
        if (user == null) {
            return null;
        }
        
        LoginResponse response = new LoginResponse(token, user);
        // 注意：LoginResponse目前只支持token和user，refreshToken需要单独处理
        return response;
    }
    
    /**
     * 创建简化的用户信息（用于列表展示）
     */
    public UserVO toSimpleVO(User user) {
        if (user == null) {
            return null;
        }
        
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setEmail(user.getEmail());
        vo.setUsername(user.getUsername());
        vo.setAvatar(user.getAvatar());
        vo.setRoleKey(user.getRoleKey().name());
        vo.setStatus(user.getStatus().name());
        vo.setCreatedAt(user.getCreatedAt());
        return vo;
    }
}
