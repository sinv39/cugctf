package com.cugctf.dto;

import com.cugctf.entity.User;
import lombok.Data;

/**
 * 登录响应DTO
 */
@Data
public class LoginResponse {
    
    private String token;
    private String refreshToken;
    private User user;
    
    public LoginResponse(String token, String refreshToken, User user) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.user = user;
    }
    
    public LoginResponse(String token, User user) {
        this.token = token;
        this.user = user;
    }
}
