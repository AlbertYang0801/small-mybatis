package com.albert.mybatis.builder;

import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.type.TypeAliasRegistry;

/**
 * 构建器的基类，建造者模式
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public abstract class BaseBuilder {

    protected final Configuration configuration;

    protected final TypeAliasRegistry typeAliasRegistry;

    public BaseBuilder(Configuration configuration) {
        this.configuration = configuration;
        this.typeAliasRegistry = this.configuration.getTypeAliasRegistry();
    }

    public Configuration getConfiguration() {
        return configuration;
    }

}
