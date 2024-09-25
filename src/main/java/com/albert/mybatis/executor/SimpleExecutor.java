package com.albert.mybatis.executor;

import com.albert.mybatis.executor.statement.StatementHandler;
import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.transaction.Transaction;
import sun.plugin2.main.server.ResultHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.List;

/**
 * Simple
 *
 * @author yangjunwei
 * @date 2024/9/24
 */
public class SimpleExecutor extends BaseExecutor {

    public SimpleExecutor(Configuration configuration, Transaction transaction) {
        super(configuration, transaction);
    }

    @Override
    protected <E> List<E> doQuery(MappedStatement ms, Object parameter, ResultHandler resultHandler, BoundSql boundSql) {
        try {
            Configuration configuration = ms.getConfiguration();
            StatementHandler statementHandler = configuration.newStatementHandler(this, ms, parameter, resultHandler, boundSql);
            //从事务模版获取链接
            Connection connection = transaction.getConnection();
            //预编译statement
            Statement statement = statementHandler.prepare(connection);
            //参数化
            statementHandler.parameterize(statement);
            //执行查询
            return statementHandler.query(statement, resultHandler);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }


}
