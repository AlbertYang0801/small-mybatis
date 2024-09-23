package com.albert.mybatis.transaction;

import com.albert.mybatis.session.TransactionIsolationLevel;

import javax.sql.DataSource;
import java.sql.Connection;

/**
 * 事务工厂
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public interface TransactionFactory {

    /**
     * 根据Conn创建事务
     *
     * @param connection
     * @return
     */
    Transaction newTransaction(Connection connection);

    /**
     * 根据数据源、事务隔离级别创建事务
     *
     * @param dataSource
     * @param transactionIsolationLevel
     * @param autoCommit
     * @return
     */
    Transaction newTransaction(DataSource dataSource, TransactionIsolationLevel transactionIsolationLevel, boolean autoCommit);


}
