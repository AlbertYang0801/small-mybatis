package com.albert.mybatis.scripting.defaults;

import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.SqlSource;
import com.albert.mybatis.scripting.xmltags.DynamicContext;
import com.albert.mybatis.scripting.xmltags.SqlNode;
import com.albert.mybatis.session.Configuration;

import java.util.HashMap;

/**
 * 原始SQL源码
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public class RawSqlSource implements SqlSource {

    private final SqlSource sqlSource;

    public RawSqlSource(Configuration configuration, SqlNode rootSqlNode, Class<?> parameterType) {
        this(configuration, getSql(configuration, rootSqlNode), parameterType);
    }

    public RawSqlSource(Configuration configuration, String sql, Class<?> parameterType) {
        SqlSourceBuilder sqlSourceParser = new SqlSourceBuilder(configuration);
        Class<?> clazz = parameterType == null ? Object.class : parameterType;
        sqlSource = sqlSourceParser.parse(sql, clazz, new HashMap<>());
    }

    @Override
    public BoundSql getBoundSql(Object parameterObject) {
        return sqlSource.getBoundSql(parameterObject);
    }

    private static String getSql(Configuration configuration, SqlNode rootSqlNode) {
        DynamicContext context = new DynamicContext(configuration, null);
        rootSqlNode.apply(context);
        return context.getSql();
    }


}
