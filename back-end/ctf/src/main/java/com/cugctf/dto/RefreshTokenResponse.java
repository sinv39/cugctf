package com.cugctf.dto;

import lombok.Data;

/**
 * 刷新令牌响应DTO
 */
@Data
public class RefreshTokenResponse {

    private String token;
    
    public RefreshTokenResponse(String token) {
        this.token = token;
    }
}
