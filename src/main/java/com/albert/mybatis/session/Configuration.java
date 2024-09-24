package com.albert.mybatis.session;

import com.albert.mybatis.bindling.MapperRegistry;
import com.albert.mybatis.datasource.UnpooledDataSource.UnpooledDataSourceFactory;
import com.albert.mybatis.datasource.druid.DruidDataSourceFactory;
import com.albert.mybatis.datasource.pooled.PooledDataSourceFactory;
import com.albert.mybatis.mapping.Environment;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.transaction.jdbc.JdbcTransactionFactory;
import com.albert.mybatis.type.TypeAliasRegistry;

import java.util.HashMap;
import java.util.Map;

/**
 * 配置项
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class Configuration {

    /**
     * 环境
     */
    protected Environment environment;

    /**
     * Mapper注册机
     */
    protected MapperRegistry mapperRegistry = new MapperRegistry();

    /**
     * Mapper映射SQL语句
     */
    protected final Map<String, MappedStatement> mappedStatements = new HashMap<>();

    /**
     * 类型别名注册机
     */
    protected final TypeAliasRegistry typeAliasRegistry = new TypeAliasRegistry();

    public Configuration() {
        //JDBC事务模版
        typeAliasRegistry.registerAlias("JDBC", JdbcTransactionFactory.class);
        //Druid数据源
        typeAliasRegistry.registerAlias("DRUID", DruidDataSourceFactory.class);

        //无池化数据连接池
        typeAliasRegistry.registerAlias("UNPOOLED", UnpooledDataSourceFactory.class);
        //有池化数据连接池
        typeAliasRegistry.registerAlias("POOLED", PooledDataSourceFactory.class);
    }


    public void addMappers(String packageName) {
        mapperRegistry.addMappers(packageName);
    }

    public <T> void addMapper(Class<T> type) {
        mapperRegistry.addMapper(type);
    }

    public <T> T getMapper(Class<T> type, SqlSession sqlSession) {
        return mapperRegistry.getMapper(type, sqlSession);
    }

    public boolean hasMapper(Class<?> type) {
        return mapperRegistry.hasMapper(type);
    }

    public void addMappedStatement(MappedStatement ms) {
        mappedStatements.put(ms.getId(), ms);
    }

    public MappedStatement getMappedStatement(String id) {
        return mappedStatements.get(id);
    }

    public TypeAliasRegistry getTypeAliasRegistry() {
        return typeAliasRegistry;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }


}
