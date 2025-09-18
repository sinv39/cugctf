package com.cugctf.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 邀请用户请求DTO
 */
@Data
public class InviteUserRequest {
    
    @NotNull(message = "被邀请用户ID不能为空")
    private Long inviteeId;
}
