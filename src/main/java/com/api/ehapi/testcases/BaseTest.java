package com.api.ehapi.testcases;


import com.api.ehapi.model.AutoCase; // 1. 导入我们自己的 AutoCase 模型
import lombok.extern.slf4j.Slf4j;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Slf4j
public class BaseTest extends AbstractTestNGSpringContextTests {

    // 2. 将成员变量的类型从 JSONObject 更改为 AutoCase
    private final AutoCase caseData;

    // 3. 构造函数现在接收一个类型安全的 AutoCase 对象
    public BaseTest(AutoCase caseData) {
        this.caseData = caseData;
    }

    @BeforeClass
    public void setUp() {
        // 4. 使用 getter 方法来访问数据，而不是 .getString("key")
        //    这样做更安全，可以在编译期就发现拼写错误
        log.info("--- Setting up test for: {} ({}) ---", caseData.getIssueKey(), caseData.getDescription());
    }

    @Test
    public void executeApiTest() {
        log.info("--- Executing test with parameters: {} ---", caseData.getParameter());

        //
        // 在这里，您可以编写真正的 API 调用和断言逻辑
        // 1. 解析 caseData.getParameter() 来获取请求体、URL等
        // 2. 使用 RestAssured 或其他 HTTP 客户端发送请求
        // 3. 对返回的响应进行断言
        //

        // 示例断言
        assert caseData.getId() != null;
    }
}
