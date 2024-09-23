package com.albert.mybatis.builder;

import com.albert.mybatis.session.Configuration;

/**
 * 构建器的基类，建造者模式
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public abstract class BaseBuilder {

    protected final Configuration configuration;

    public BaseBuilder(Configuration configuration) {
        this.configuration = configuration;
    }

    public Configuration getConfiguration() {
        return configuration;
    }

}
