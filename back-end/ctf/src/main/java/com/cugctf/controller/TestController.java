package com.cugctf.controller;

import com.cugctf.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 */
@RestController
@RequestMapping("/test")
public class TestController {
    
    @GetMapping("/hello")
    public Result<String> hello() {
        return Result.success("Hello from CUGCTF Backend!", "测试成功");
    }
    
    @GetMapping("/status")
    public Result<Map<String, Object>> status() {
        Map<String, Object> data = new HashMap<>();
        data.put("service", "CUGCTF Backend");
        data.put("version", "1.0.0");
        data.put("status", "running");
        data.put("timestamp", System.currentTimeMillis());
        
        return Result.success("服务运行正常", data);
    }
}
