package com.api.ehapi.testcases;
import com.api.ehapi.model.AutoCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.testng.ITestContext;
import org.testng.annotations.Factory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
public class TestRunFactory {

    /**
     * TestNG 的工厂方法。
     * 我们不再使用 @Parameters，而是直接注入 ITestContext。
     * 这种方式更健壮，可以主动地从上下文中获取所有我们需要的参数。
     *
     * @param context TestNG 提供的当前测试上下文
     * @return 一个包含所有测试类实例的对象数组
     */
    @SneakyThrows
    @Factory
    public Object[] createInstances(ITestContext context) {
        log.info("TestRunFactory: Actively creating instances from ITestContext.");

        // 1. 从测试上下文中获取由 AlterSuiteListener 动态添加的所有参数
        Map<String, String> allParameters = context.getCurrentXmlTest().getAllParameters();

        List<Object> testInstances = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        // 2. 遍历所有参数，只处理我们约定的 "case_" 前缀的参数
        for (Map.Entry<String, String> entry : allParameters.entrySet()) {
            if (entry.getKey().startsWith("case_")) {
                try {
                    String caseJson = entry.getValue();
                    log.debug("Parsing test case JSON: {}", caseJson);
                    // 将 JSON 字符串反序列化为我们之前定义的 AutoCase Model
                    AutoCase caseData = objectMapper.readValue(caseJson, AutoCase.class);
                    // 为每个用例数据创建一个 BaseTest 实例
                    testInstances.add(new BaseTest(caseData));
                } catch (Exception e) {
                    log.error("Failed to parse test case JSON for parameter '{}'", entry.getKey(), e);
                }
            }
        }

        log.info("TestRunFactory: Successfully created {} test instances.", testInstances.size());
        return testInstances.toArray();
    }
}
