package com.api.ehapi.controller;

import com.api.ehapi.service.TestTriggerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tests")
public class TestController {

    private final TestTriggerService testTriggerService;

    @Autowired
    public TestController(TestTriggerService testTriggerService) {
        this.testTriggerService = testTriggerService;
    }

    @PostMapping("/run")
    public ResponseEntity<String> runTests() {
        // 调用异步服务来触发测试
        testTriggerService.runTestAsync();

        // 立即返回响应，告诉调用者请求已被接受
        return ResponseEntity.accepted().body("Test execution request accepted. Tests are running in the background.");
    }
}
