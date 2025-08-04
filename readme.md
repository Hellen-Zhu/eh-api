您的项目结构 eh-api 主要分为两个核心部分：

1. src/main - 测试执行引擎 (核心生产代码)

这是您整个“测试即服务”(Testing as a Service)应用的核心业务逻辑。它包含了所有使自动化测试能够被动态触发、数据驱动并执行的组件。

controller:

TestController: 提供一个 RESTful API 端点 (/api/v1/tests/run)，作为外部系统（如 Jenkins, GitLab CI, 或测试平台前端）触发测试的入口。

service:

TestTriggerService: 业务逻辑层，负责接收来自 Controller 的请求，并以异步方式启动测试流程，确保 API 请求能够立即返回。

runner:

TestRunner: 一个纯粹的 TestNG 执行器。它接收一个 testng.xml 的路径，并以编程方式启动 TestNG 引擎。它与具体的测试逻辑完全解耦。

listeners:

AlterSuiteListener: 框架的“总导演”。它在 TestNG 运行前被触发，通过 SpringContextHelper 连接到数据库，从 auto_case 表中拉取需要执行的测试用例，并动态地将这些用例作为参数注入到 TestNG 的 <test> 标签中。

testcases:

TestRunFactory: 测试的“演员招募官”。它使用 TestNG 的 @Factory 模式，接收由 AlterSuiteListener 准备好的参数（每一个参数都代表一个从数据库读取的测试用例），并为每个用例动态地创建一个 BaseTest 实例。

BaseTest: 测试的“执行模板”。这是一个标准的、继承了 Spring Test 支持的 TestNG 测试类。每个 BaseTest 实例都代表一个具体的数据库测试用例，并负责执行该用例的 API 调用和断言。

mapper & model:

标准的数据访问层，负责与数据库交互，为 AlterSuiteListener 提供测试用例数据。

resources:

application.yml: 主应用的配置文件，定义了生产环境或默认环境的数据库连接等。

testng.xml: 测试流程的静态“蓝图”。它本身不包含具体的测试用例，而是定义了使用哪个监听器 (AlterSuiteListener) 和哪个测试工厂 (TestRunFactory)。

mappers/DBMapper.xml: MyBatis 的 SQL 映射文件。

2. src/test - 本地开发与框架自测

这个目录现在回归了它的本意：存放用于验证 main 目录中代码正确性的测试，以及供开发人员本地快速调试的固定用例。

您可以在这里创建传统的 TestNG 测试类，例如 LoginSanityTest.java。

这些测试类可以通过在 testng.xml 中明确指定 <class> 标签来运行。

src/test/resources 下可以存放测试专用的配置文件，如 application-test.yml，用于在测试时连接内存数据库或测试专用数据库。

工作流程图
下面是两种执行模式下的数据和控制流程图，可以帮助您更直观地理解框架是如何工作的。

模式一：API 触发执行 (平台化模式)
graph TD
A[外部系统/用户] -- POST /api/v1/tests/run --> B(TestController);
B -- 调用 --> C{TestTriggerService};
C -- 异步启动 --> D(TestRunner);
D -- 加载并运行 --> E["testng.xml (在 main/resources)"];
E -- 触发 --> F(AlterSuiteListener);
F -- 访问Spring上下文 --> G(SpringContextHelper);
G -- 获取Bean --> H(DBMapper);
H -- 查询数据库 --> I[(auto_case 表)];
I -- 返回测试用例数据 --> F;
F -- 动态添加参数到 --> J(TestRunFactory);
J -- 为每个用例创建实例 --> K{BaseTest 实例1};
J -- 为每个用例创建实例 --> L{BaseTest 实例2};
J -- 为每个用例创建实例 --> M{...};
K -- 执行测试 --> N[调用外部API];
L -- 执行测试 --> N;

模式二：本地 TestNG 执行
graph TD
A[开发者] -- 右键运行 --> B["testng.xml (在 main/resources)"];
B -- 触发 --> C(AlterSuiteListener);
C -- 访问Spring上下文 --> D(SpringContextHelper);
D -- 获取Bean --> E(DBMapper);
E -- 查询数据库 --> F[(auto_case 表)];
F -- 返回测试用例数据 --> C;
C -- 动态添加参数到 --> G(TestRunFactory);
G -- 为每个用例创建实例 --> H{BaseTest 实例};
H -- 执行测试 --> I[调用外部API];
subgraph "同时执行"
B -- 也可执行 --> J["在 test/java 下的本地测试类"];
J -- 执行测试 --> I;
end

总结
您现在拥有的是一个真正意义上的企业级自动化测试框架。它不仅功能强大，支持数据驱动和动态执行，而且架构清晰，职责分离，为未来的扩展和维护打下了坚实的基础。恭喜您，我们共同完成了这个非常棒的系统！