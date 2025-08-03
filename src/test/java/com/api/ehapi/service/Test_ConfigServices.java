package com.api.ehapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.Test;

// 加载 Spring Boot 上下文
@SpringBootTest
// 激活 "test" profile, 这会让 Spring Boot 加载 application-test.yml
@ActiveProfiles("test")
public class Test_ConfigServices extends AbstractTestNGSpringContextTests {

    @Autowired
    private ConfigService configService;

    // 注意：这里的 @Test 是 org.testng.annotations.Test
    @Test
    public void testGetAutomationToolUrl() {

        // 这是一个集成的例子，需要测试数据库中有对应数据
         String url = configService.getAutomationToolUrl();
         Assert.assertEquals(url, "https://auto-test.nsroot.com");
         System.out.println(url);

        // 这里我们只做一个简单的断言，证明 Service 被成功注入和调用
//        Assert.assertNotNull(configService, "ConfigService should be injected");
    }
}