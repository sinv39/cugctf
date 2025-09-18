package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.entity.User;
import com.cugctf.entity.Message;
import com.cugctf.service.UserService;
import com.cugctf.service.MessageService;
import com.cugctf.dto.ChangePasswordRequest;
import com.cugctf.dto.UpdateUserInfoRequest;
import com.cugctf.vo.UserVO;
import com.cugctf.vo.MessageVO;
import com.cugctf.converter.UserConverter;
import com.cugctf.converter.MessageConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 用户个人信息管理控制器
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;
    private final MessageService messageService;
    private final UserConverter userConverter;
    private final MessageConverter messageConverter;

    /**
     * 获取当前用户角色
     */
    @GetMapping("/role")
    public Result<Map<String, String>> getCurrentUserRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        Map<String, String> roleData = Map.of("roleKey", user.getRoleKey().name());
        return Result.success("获取成功", roleData);
    }

    /**
     * 更新头像
     */
    @PostMapping("/avatar")
    public Result<Void> updateAvatar(@RequestBody Map<String, String> request) {
        String avatar = request.get("avatar");
        if (avatar == null || avatar.trim().isEmpty()) {
            return Result.error("头像不能为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        userService.updateAvatar(user.getId(), avatar);
        return Result.success("头像更新成功", null);
    }

    /**
     * 更新用户名
     */
    @PostMapping("/username")
    public Result<Void> updateUsername(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        if (username == null || username.trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        userService.updateUsername(user.getId(), username);
        return Result.success("用户名更新成功", null);
    }

    /**
     * 修改密码
     */
    @PostMapping("/password")
    public Result<Void> changePassword(@RequestBody ChangePasswordRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        userService.changePassword(user.getId(), request);
        return Result.success("密码修改成功", null);
    }

    /**
     * 获取消息列表
     */
    @GetMapping("/messages")
    public Result<List<MessageVO>> getMessages() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        List<Message> messages = messageService.getUserMessages(user.getId());
        List<MessageVO> messageVOs = messages.stream()
                .map(messageConverter::toVO)
                .toList();
        return Result.success("获取成功", messageVOs);
    }

    /**
     * 标记消息为已读
     */
    @PostMapping("/messages/{messageId}/read")
    public Result<Void> markMessageAsRead(@PathVariable Long messageId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        
        messageService.markAsRead(messageId, user.getId());
        return Result.success("标记成功", null);
    }
}
