package com.yxw.study.springaidemo.controller;

import com.yxw.study.springaidemo.service.ResilientAiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 熔断器测试控制器
 */
@RestController
@RequestMapping("/api/circuit-breaker")
@RequiredArgsConstructor
public class CircuitBreakerTestController {

    private final ResilientAiService resilientAiService;

    /**
     * 测试熔断器
     */
    @GetMapping("/test")
    public String testCircuitBreaker(@RequestParam(defaultValue = "测试输入") String input) {
        return resilientAiService.callAiService(input);
    }
}
