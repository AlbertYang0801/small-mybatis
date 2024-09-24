package com.albert.mybatis.executor.statement;

import com.albert.mybatis.executor.Executor;
import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import sun.plugin2.main.server.ResultHandler;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 * @author yangjunwei
 * @date 2024/9/24
 */
public class PreparedStatementHandler extends BaseStatementHandler {

    public PreparedStatementHandler(Executor executor, MappedStatement mappedStatement, Object parameterObject, ResultHandler resultHandler, BoundSql boundSql) {
        super(executor, mappedStatement, parameterObject, resultHandler, boundSql);
    }

    @Override
    public void parameterize(Statement statement) throws SQLException {
        //预编译SQL参数
        PreparedStatement preparedStatement = (PreparedStatement) statement;
        //TODO 参数写死第一个了
        preparedStatement.setLong(1, Long.parseLong(((Object[]) parameterObject)[0].toString()));
    }

    @Override
    public <E> List<E> query(Statement statement, ResultHandler resultHandler) throws SQLException {
        PreparedStatement preparedStatement = (PreparedStatement) statement;
        //执行SQL
        preparedStatement.execute();
        //处理SQL结果
        return resultSetHandler.handleResultSets(preparedStatement);
    }

    @Override
    protected Statement instantiateStatement(Connection connection) throws SQLException {
        String sql = boundSql.getSql();
        return (Statement) connection.prepareStatement(sql);
    }


}
