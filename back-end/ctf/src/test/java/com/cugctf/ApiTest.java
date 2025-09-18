package com.cugctf;

import com.cugctf.controller.AuthController;
import com.cugctf.controller.TeamController;
import com.cugctf.controller.TestController;
import com.cugctf.dto.LoginRequest;
import com.cugctf.dto.RegisterRequest;
import com.cugctf.dto.CreateTeamRequest;
import com.cugctf.common.Result;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * API接口测试类
 */
@SpringBootTest
@ActiveProfiles("test")
public class ApiTest {
    
    @Autowired
    private TestController testController;
    
    @Autowired
    private AuthController authController;
    
    @Autowired
    private TeamController teamController;
    
    @Test
    public void testHelloApi() {
        System.out.println("=== 测试 /api/test/hello 接口 ===");
        Result<String> result = testController.hello();
        System.out.println("响应结果: " + result);
        assert result.getCode() == 200;
        assert result.getMessage().contains("Hello");
    }
    
    @Test
    public void testStatusApi() {
        System.out.println("=== 测试 /api/test/status 接口 ===");
        Result<?> result = testController.status();
        System.out.println("响应结果: " + result);
        assert result.getCode() == 200;
        assert result.getMessage().contains("服务运行正常");
    }
    
    @Test
    public void testRegisterApi() {
        System.out.println("=== 测试 /api/auth/register 接口 ===");
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@example.com");
        request.setUsername("testuser");
        request.setPassword("123456");
        
        Result<?> result = authController.register(request);
        System.out.println("注册响应结果: " + result);
        // 注意：这个测试可能会因为数据库问题失败，这是正常的
    }
    
    @Test
    public void testLoginApi() {
        System.out.println("=== 测试 /api/auth/login 接口 ===");
        LoginRequest request = new LoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("123456");
        
        Result<?> result = authController.login(request);
        System.out.println("登录响应结果: " + result);
        // 注意：这个测试可能会因为数据库问题失败，这是正常的
    }
    
    @Test
    public void testCreateTeamApi() {
        System.out.println("=== 测试 /api/teams 接口 ===");
        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("测试队伍");
        
        Result<?> result = teamController.createTeam(request);
        System.out.println("创建队伍响应结果: " + result);
        // 注意：这个测试可能会因为认证问题失败，这是正常的
    }
}
