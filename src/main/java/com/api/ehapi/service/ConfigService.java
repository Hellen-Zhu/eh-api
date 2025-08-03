package com.api.ehapi.service;

import com.api.ehapi.mapper.DBMapper;
import org.springframework.stereotype.Service;

@Service
public class ConfigService {

    private final DBMapper dbMapper;

    // Spring 推荐使用构造函数注入
    public ConfigService(DBMapper dbMapper) {
        this.dbMapper = dbMapper;
    }

    public String getAutomationToolUrl() {
        String url = dbMapper.findVariableValueByKey("automation-tool.service.url");
        if (url == null) {
            throw new IllegalStateException("Configuration 'automation-tool.service.url' not found!");
        }
        return url;
    }
}