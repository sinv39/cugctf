package com.cugctf.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cugctf.entity.User;
import com.cugctf.enums.UserRole;
import com.cugctf.enums.UserStatus;
import com.cugctf.dto.ChangePasswordRequest;

import java.util.List;
import java.util.Map;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {
    
    /**
     * 用户注册
     */
    User register(String email, String username, String password);
    
    /**
     * 用户登录
     */
    String login(String email, String password);
    
    /**
     * 根据邮箱查找用户
     */
    User findByEmail(String email);
    
    /**
     * 根据用户名查找用户
     */
    User findByUsername(String username);
    
    /**
     * 修改密码
     */
    boolean changePassword(Long userId, String oldPassword, String newPassword);
    
    /**
     * 修改密码（使用DTO）
     */
    void changePassword(Long userId, ChangePasswordRequest request);
    
    /**
     * 重置密码
     */
    boolean resetPassword(Long userId, String newPassword);
    
    /**
     * 更新用户信息
     */
    boolean updateUserInfo(Long userId, String username, String avatar);
    
    /**
     * 更新头像
     */
    void updateAvatar(Long userId, String avatar);
    
    /**
     * 更新用户名
     */
    void updateUsername(Long userId, String username);
    
    /**
     * 更新用户状态
     */
    boolean updateUserStatus(Long userId, UserStatus status);
    
    /**
     * 更新用户角色
     */
    boolean updateUserRole(Long userId, UserRole role);
    
    /**
     * 获取用户列表
     */
    List<User> getUserList(int page, int size, String keyword);
    
    /**
     * 获取管理员用户列表
     */
    List<Map<String, Object>> getAdminUserList();
    
    /**
     * 封禁用户
     */
    void banUser(Long userId);
    
    /**
     * 解封用户
     */
    void unbanUser(Long userId);
    
    /**
     * 验证密码
     */
    boolean verifyPassword(String rawPassword, String encodedPassword);
}
