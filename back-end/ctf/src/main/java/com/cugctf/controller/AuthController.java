package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.dto.*;
import com.cugctf.entity.RefreshToken;
import com.cugctf.entity.User;
import com.cugctf.service.RefreshTokenService;
import com.cugctf.service.UserService;
import com.cugctf.utils.JwtUtils;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private RefreshTokenService refreshTokenService;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<Object> register(@Valid @RequestBody RegisterRequest request) {
        try {
            userService.register(request.getEmail(), request.getUsername(), request.getPassword());
            return Result.success("注册成功", null);
        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            String token = userService.login(request.getEmail(), request.getPassword());
            User user = userService.findByEmail(request.getEmail());
            
            // 创建刷新令牌
            String refreshToken = refreshTokenService.createRefreshToken(user.getId());
            
            LoginResponse response = new LoginResponse(token, refreshToken, user);
            return Result.success("登录成功", response);
        } catch (Exception e) {
            log.error("用户登录失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 刷新令牌
     */
    @PostMapping("/refresh")
    public Result<RefreshTokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        try {
            RefreshToken refreshToken = refreshTokenService.validateRefreshToken(request.getRefreshToken());
            if (refreshToken == null) {
                return Result.error("刷新令牌无效或已过期");
            }
            
            // 获取用户信息
            User user = userService.getById(refreshToken.getUserId());
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 生成新的JWT令牌
            String newToken = jwtUtils.generateToken(user.getId(), user.getEmail(), user.getRoleKey().getKey());
            
            return Result.success("令牌刷新成功", new RefreshTokenResponse(newToken));
        } catch (Exception e) {
            log.error("刷新令牌失败: {}", e.getMessage());
            return Result.error("刷新令牌失败");
        }
    }
    
    /**
     * 获取当前用户信息
     */
    @GetMapping("/me")
    public Result<User> getCurrentUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            if (user == null) {
                return Result.error("用户不存在");
            }
            // 清除密码信息
            user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            log.error("获取用户信息失败: {}", e.getMessage());
            return Result.error("获取用户信息失败");
        }
    }
    
    /**
     * 修改密码
     */
    @PostMapping("/change-password")
    public Result<Object> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = userService.changePassword(user.getId(), request.getOldPassword(), request.getNewPassword());
            if (success) {
                return Result.success("密码修改成功");
            } else {
                return Result.error("密码修改失败");
            }
        } catch (Exception e) {
            log.error("修改密码失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 更新用户信息
     */
    @PutMapping("/profile")
    public Result<User> updateProfile(@Valid @RequestBody UpdateUserInfoRequest request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.findByEmail(email);
            
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            boolean success = userService.updateUserInfo(user.getId(), request.getUsername(), request.getAvatar());
            if (success) {
                User updatedUser = userService.getById(user.getId());
                updatedUser.setPassword(null);
                return Result.success("用户信息更新成功", updatedUser);
            } else {
                return Result.error("用户信息更新失败");
            }
        } catch (Exception e) {
            log.error("更新用户信息失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public Result<Object> logout() {
        // JWT是无状态的，这里只是返回成功响应
        // 实际的token失效可以通过前端删除token或设置黑名单实现
        return Result.success("退出登录成功");
    }
}
