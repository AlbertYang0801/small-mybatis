package com.albert.mybatis.transaction.jdbc;

import com.albert.mybatis.session.TransactionIsolationLevel;
import com.albert.mybatis.transaction.Transaction;
import com.albert.mybatis.transaction.TransactionFactory;

import javax.sql.DataSource;
import java.sql.Connection;

/**
 * @author yangjunwei
 * @date 2024/9/23
 */
public class JdbcTransactionFactory implements TransactionFactory {

    @Override
    public Transaction newTransaction(Connection connection) {
        return new JdbcTransaction(connection);
    }

    @Override
    public Transaction newTransaction(DataSource dataSource, TransactionIsolationLevel transactionIsolationLevel, boolean autoCommit) {
        return new JdbcTransaction(dataSource, transactionIsolationLevel, autoCommit);
    }


}
