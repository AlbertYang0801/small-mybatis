package com.albert.mybatis.executor.statement;

import com.albert.mybatis.executor.Executor;
import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import com.sun.xml.internal.rngom.parse.host.Base;
import sun.plugin2.main.server.ResultHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.List;

/**
 * @author yangjunwei
 * @date 2024/9/25
 */
public class SimpleStatementHandler extends BaseStatementHandler {

    public SimpleStatementHandler(Executor executor, MappedStatement mappedStatement, Object parameterObject, ResultHandler resultHandler, BoundSql boundSql) {
        super(executor, mappedStatement, parameterObject, resultHandler, boundSql);
    }

    @Override
    protected Statement instantiateStatement(Connection connection) throws SQLException {
        return connection.createStatement();
    }

    @Override
    public void parameterize(Statement statement) throws SQLException {
        //TODO param
    }

    @Override
    public <E> List<E> query(Statement statement, ResultHandler resultHandler) throws SQLException {
        //解析SQL
        String sql = boundSql.getSql();
        //执行SQL
        statement.execute(sql);
        //处理结果集
        return resultSetHandler.handleResultSets(statement);
    }


}
