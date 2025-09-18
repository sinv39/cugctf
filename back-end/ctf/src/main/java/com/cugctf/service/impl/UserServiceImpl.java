package com.cugctf.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cugctf.entity.User;
import com.cugctf.enums.UserRole;
import com.cugctf.enums.UserStatus;
import com.cugctf.mapper.UserMapper;
import com.cugctf.service.UserService;
import com.cugctf.utils.JwtUtils;
import com.cugctf.dto.ChangePasswordRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * 用户服务实现类
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    @Override
    public User register(String email, String username, String password) {
        // 检查邮箱是否已存在
        if (findByEmail(email) != null) {
            throw new RuntimeException("邮箱已存在");
        }
        
        // 检查用户名是否已存在
        if (findByUsername(username) != null) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 创建用户
        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRoleKey(UserRole.STUDENT);
        user.setStatus(UserStatus.ACTIVE);
        
        save(user);
        return user;
    }
    
    @Override
    public String login(String email, String password) {
        User user = findByEmail(email);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new RuntimeException("账户已被禁用");
        }
        
        if (!verifyPassword(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        
        return jwtUtils.generateToken(user.getId(), user.getEmail(), user.getRoleKey().getKey());
    }
    
    @Override
    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }
    
    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    
    @Override
    public boolean changePassword(Long userId, String oldPassword, String newPassword) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        if (!verifyPassword(oldPassword, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        return updateById(user);
    }
    
    @Override
    public void changePassword(Long userId, ChangePasswordRequest request) {
        // 验证新密码和确认密码是否一致
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("两次输入的密码不一致");
        }
        
        // 验证密码格式（这里可以添加更复杂的验证逻辑）
        if (request.getNewPassword().length() < 6) {
            throw new RuntimeException("密码长度不能少于6位");
        }
        
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        updateById(user);
    }
    
    @Override
    public boolean resetPassword(Long userId, String newPassword) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        return updateById(user);
    }
    
    @Override
    public boolean updateUserInfo(Long userId, String username, String avatar) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        if (StringUtils.hasText(username)) {
            // 检查用户名是否已被其他用户使用
            User existingUser = findByUsername(username);
            if (existingUser != null && !existingUser.getId().equals(userId)) {
                throw new RuntimeException("用户名已被使用");
            }
            user.setUsername(username);
        }
        
        if (StringUtils.hasText(avatar)) {
            user.setAvatar(avatar);
        }
        
        return updateById(user);
    }
    
    @Override
    public boolean updateUserStatus(Long userId, UserStatus status) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        user.setStatus(status);
        return updateById(user);
    }
    
    @Override
    public boolean updateUserRole(Long userId, UserRole role) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        user.setRoleKey(role);
        return updateById(user);
    }
    
    @Override
    public List<User> getUserList(int page, int size, String keyword) {
        Page<User> pageParam = new Page<>(page, size);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            queryWrapper.like("username", keyword)
                       .or()
                       .like("email", keyword);
        }
        
        queryWrapper.orderByDesc("created_at");
        Page<User> result = page(pageParam, queryWrapper);
        return result.getRecords();
    }
    
    @Override
    public boolean verifyPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
    
    @Override
    public void updateAvatar(Long userId, String avatar) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        user.setAvatar(avatar);
        updateById(user);
    }
    
    @Override
    public void updateUsername(Long userId, String username) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 检查用户名是否已被其他用户使用
        User existingUser = findByUsername(username);
        if (existingUser != null && !existingUser.getId().equals(userId)) {
            throw new RuntimeException("用户名已被使用");
        }
        
        user.setUsername(username);
        updateById(user);
    }
    
    @Override
    public List<Map<String, Object>> getAdminUserList() {
        List<User> users = list();
        return users.stream().map(user -> {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", user.getId());
            userMap.put("email", user.getEmail());
            userMap.put("username", user.getUsername());
            userMap.put("roleKey", user.getRoleKey().name());
            userMap.put("status", user.getStatus().name());
            userMap.put("createdAt", user.getCreatedAt());
            return userMap;
        }).toList();
    }
    
    @Override
    public void banUser(Long userId) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setStatus(UserStatus.BANNED);
        updateById(user);
    }
    
    @Override
    public void unbanUser(Long userId) {
        User user = getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setStatus(UserStatus.ACTIVE);
        updateById(user);
    }
}
