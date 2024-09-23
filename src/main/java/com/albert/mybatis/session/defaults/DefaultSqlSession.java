package com.albert.mybatis.session.defaults;

import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.session.SqlSession;

/**
 * 默认SqlSession实现类
 * @author Albert.Yang
 * @date 2024/9/22 22:36
 */
public class DefaultSqlSession implements SqlSession {

    /**
     * 映射器注册机
     */
    private Configuration configuration;

    public DefaultSqlSession(Configuration mapperRegistry) {
        this.configuration = mapperRegistry;
    }

    @Override
    public <T> T selectOne(String statement) {
        return (T) ("你被代理了！" + statement);
    }

    @Override
    public <T> T selectOne(String statement, Object parameter) {
        return (T) ("你被代理了！" + "方法：" + statement + " 入参：" + parameter);
    }

    @Override
    public <T> T getMapper(Class<T> type) {
        return configuration.getMapper(type, this);
    }


}
