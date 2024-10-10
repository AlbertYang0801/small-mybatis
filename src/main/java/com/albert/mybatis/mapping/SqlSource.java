package com.albert.mybatis.mapping;

/**
 * 获取原始SQL
 * @author yangjunwei
 * @date 2024/9/30
 */
@FunctionalInterface
public interface SqlSource {

    BoundSql getBoundSql(Object parameterObject);


}
