package com.api.ehapi.service;


import com.api.ehapi.runner.TestRunner;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

@Service
public class TestTriggerService {

    /**
     * 异步执行测试的方法。
     * 未来这个方法可以接收参数，来决定运行哪个 suite 文件。
     */
    @Async("testTaskExecutor")
    public void runTestAsync() {
        // 1. 定义 testng.xml 相对于项目根目录的文件路径
        String suiteXmlPath = "src/main/resources/testng.xml";

        try {
            // 2. 使用文件系统路径来创建输入流
            File suiteFile = new File(suiteXmlPath);
            InputStream suiteInputStream = new FileInputStream(suiteFile);

            // 3. 将输入流和文件路径名传递给 TestRunner 的构造函数
            TestRunner testRunner = new TestRunner(suiteInputStream, suiteFile.getName());

            // 4. 运行任务
            testRunner.run();

        } catch (FileNotFoundException e) {
            // 健壮的错误处理
            System.err.println("FATAL ERROR: Test suite file not found at path: " + suiteXmlPath);
            System.err.println("Please ensure the application is run from the project's root directory.");
            e.printStackTrace();


        }
    }
}
