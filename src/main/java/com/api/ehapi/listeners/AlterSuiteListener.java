package com.api.ehapi.listeners;

import com.api.ehapi.helpers.SpringContextHelper;
import com.api.ehapi.mapper.DBMapper;
import com.api.ehapi.model.AutoCase;
import lombok.extern.slf4j.Slf4j;
import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class AlterSuiteListener implements IAlterSuiteListener {

    @Override
    public void alter(List<XmlSuite> suites) {
        // suites.get(0) 获取的是 testng.xml 中定义的那个 <suite>
        XmlSuite mainSuite = suites.get(0);
        log.info("AlterSuiteListener: 开始动态构建测试套件 '{}'...", mainSuite.getName());

        // 1. 通过 SpringContextHelper 获取 Mapper Bean
        DBMapper autoCaseMapper = SpringContextHelper.getBean(DBMapper.class);

        // 2. 从数据库中获取所有启用的测试用例
        // 注意：这里的查询条件可以根据传入的参数动态构建，这里为简化示例，查询所有
        List<AutoCase> casesFromDB = autoCaseMapper.findCasesByCondition("enable = true");
        log.info("从数据库中获取到 {} 个启用的测试用例。", casesFromDB.size());

        // 3. 将从数据库获取的测试用例，动态地添加到 <test> 标签的参数中
        // TestRunFactory 将会读取这些参数来创建测试实例
        XmlTest mainTest = mainSuite.getTests().get(0); // 获取 <test name="Dynamic-Test-Execution">

        // 将每个测试用例的信息（这里简化为 issueKey 和 description）设置为参数
        // key 的格式为 "case_1", "case_2", ...
        // value 的格式为 JSON 字符串，包含了用例的详细信息
        for (int i = 0; i < casesFromDB.size(); i++) {
            AutoCase testCase = casesFromDB.get(i);
            // 在实际项目中，这里会将整个 testCase 对象序列化为 JSON 字符串
            String caseAsJson = convertCaseToJson(testCase);
            mainTest.addParameter("case_" + (i + 1), caseAsJson);
        }

        log.info("动态参数添加完毕，TestNG 将根据这些参数创建测试。");
    }

    // 一个辅助方法，用于将 AutoCase 对象转换为 JSON 字符串（这里用简单拼接模拟）
    private String convertCaseToJson(AutoCase testCase) {
        return String.format("{\"issueKey\":\"%s\", \"description\":\"%s\", \"parameter\":\"%s\"}",
                testCase.getIssueKey(), testCase.getDescription(), testCase.getParameter());
    }
}
