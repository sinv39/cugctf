package com.cugctf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 创建队伍请求DTO
 */
@Data
public class CreateTeamRequest {
    
    @NotBlank(message = "队伍名称不能为空")
    @Size(min = 2, max = 50, message = "队伍名称长度必须在2-50个字符之间")
    private String name;
}
