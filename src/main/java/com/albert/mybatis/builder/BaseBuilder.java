package com.albert.mybatis.builder;

import com.albert.mybatis.reflection.property.PropertyTokenizer;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.type.TypeAliasRegistry;
import com.albert.mybatis.type.TypeHandlerRegistry;


/**
 * 构建器的基类，建造者模式
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public abstract class BaseBuilder {

    protected final Configuration configuration;

    protected final TypeAliasRegistry typeAliasRegistry;

    protected final TypeHandlerRegistry typeHandlerRegistry;

    public BaseBuilder(Configuration configuration) {
        this.configuration = configuration;
        this.typeAliasRegistry = this.configuration.getTypeAliasRegistry();
        this.typeHandlerRegistry = this.configuration.getTypeHandlerRegistry();
    }

    public Configuration getConfiguration() {
        return configuration;
    }

    protected Class<?> resolveAlias(String alias) {
        return typeAliasRegistry.resolveAlias(alias);
    }


}
