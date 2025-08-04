package com.api.ehapi.helpers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * 一个辅助类，用于在非 Spring 管理的类中获取 Spring 上下文和 Bean。
 * 这对于像 TestNG Listener 这样的由 TestNG 实例化的类非常有用。
 */
@Component
public class SpringContextHelper implements ApplicationContextAware {

    private static ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext context) {
        applicationContext = context;
    }

    /**
     * 获取 Spring 上下文。
     * @return ApplicationContext
     */
    public static ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * 根据类型获取 Bean。
     * @param beanClass Bean 的 Class 对象
     * @return Bean 实例
     */
    public static <T> T getBean(Class<T> beanClass) {
        return applicationContext.getBean(beanClass);
    }
}
