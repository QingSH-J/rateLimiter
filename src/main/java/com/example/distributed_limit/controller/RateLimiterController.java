package com.example.distributed_limit.controller;

import java.util.concurrent.TimeUnit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.distributed_limit.annotation.RateLimiter;


@RestController
public class RateLimiterController {
    @GetMapping("/api/resource")
    @RateLimiter(limit = 4, period = 60, timeUnit = TimeUnit.SECONDS)
    public String getMethodName(@RequestParam String param) {
        return "这是阁下请求的资源";
    }
    
}
