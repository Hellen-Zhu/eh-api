package com.api.ehapi.mapper;

import com.api.ehapi.model.AutoBaseurl;
import com.api.ehapi.model.AutoCase;
import com.api.ehapi.model.AutoEndpoint;
import com.api.ehapi.model.AutoSystemVariable;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 一个统一的 Mapper 接口，用于处理所有表的数据库操作。
 * 注意：这不是推荐的最佳实践，推荐为每个 Model 创建独立的 Mapper。
 */
@Mapper
public interface DBMapper {

    // === AutoCase 表相关的方法 ===
    /**
     * 根据动态条件查询测试用例。
     * @param condition 动态的 WHERE 子句条件
     * @return 符合条件的测试用例列表
     */
    List<AutoCase> findCasesByCondition(@Param("condition") String condition);


    // === AutoEndpoint 表相关的方法 ===
    /**
     * 查询所有的 API 端点信息。
     * @return 所有端点的列表
     */
    List<AutoEndpoint> findAllEndpoints();


    // === AutoBaseurl 表相关的方法 ===
    /**
     * 根据动态条件查询 Base URL。
     * @param env 环境变量，例如 'dev'
     * @param dailyrefresh 刷新标识
     * @param condition 动态的 WHERE 子句条件
     * @return 符合条件的 Base URL 列表
     */
    List<AutoBaseurl> findBaseurlsByCondition(
            @Param("env") String env,
            @Param("dailyrefresh") String dailyrefresh,
            @Param("condition") String condition
    );

    // === AutoSystemVariable 表相关的方法 ===
    /**
     * 查询所有的系统变量。
     * @return 所有系统变量的列表
     */
    List<AutoSystemVariable> findAllSystemVariables();

    /**
     * 根据配置键安全地查询配置值。
     * @param configKey 配置键
     * @return 配置值
     */
    String findVariableValueByKey(@Param("configKey") String configKey);
}
