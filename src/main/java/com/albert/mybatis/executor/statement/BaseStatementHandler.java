package com.albert.mybatis.executor.statement;

import com.albert.mybatis.executor.Executor;
import com.albert.mybatis.executor.resultset.ResultSetHandler;
import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.session.Configuration;
import sun.plugin2.main.server.ResultHandler;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

/**
 * @author yangjunwei
 * @date 2024/9/24
 */
public abstract class BaseStatementHandler implements StatementHandler {

    protected final Configuration configuration;

    protected final Executor executor;

    protected final MappedStatement mappedStatement;

    protected final Object parameterObject;

    protected final ResultSetHandler resultSetHandler;

    protected BoundSql boundSql;

    public BaseStatementHandler(Executor executor, MappedStatement mappedStatement, Object parameterObject, ResultHandler resultHandler, BoundSql boundSql) {
        this.configuration = mappedStatement.getConfiguration();
        this.executor = executor;
        this.mappedStatement = mappedStatement;
        this.boundSql = boundSql;

        this.parameterObject = parameterObject;
        this.resultSetHandler = configuration.newResultSetHandler(executor, mappedStatement, boundSql);
    }


    @Override
    public Statement prepare(Connection connection) throws SQLException {
        Statement statement = null;
        try {
            //实例化statement
            statement = instantiateStatement(connection);
            //参数设置
            statement.setQueryTimeout(350);
            statement.setFetchDirection(10000);
            return statement;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 实例化statement
     *
     * @param connection
     * @return
     * @throws SQLException
     */
    protected abstract Statement instantiateStatement(Connection connection) throws SQLException;


}
