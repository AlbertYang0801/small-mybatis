package com.albert.mybatis.session.defaults;

import com.albert.mybatis.executor.Executor;
import com.albert.mybatis.mapping.Environment;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.session.SqlSession;
import com.albert.mybatis.session.SqlSessionFactory;
import com.albert.mybatis.session.TransactionIsolationLevel;
import com.albert.mybatis.transaction.Transaction;
import com.albert.mybatis.transaction.TransactionFactory;

import java.sql.SQLException;

/**
 * @author Albert.Yang
 * @date 2024/9/22 22:43
 */
public class DefaultSqlSessionFactory implements SqlSessionFactory {

    private final Configuration configuration;

    public DefaultSqlSessionFactory(Configuration configuration) {
        this.configuration = configuration;
    }

    @Override
    public SqlSession openSession() {
        Transaction tx = null;
        try {
            //构造事务模版
            Environment environment = configuration.getEnvironment();
            TransactionFactory transactionFactory = environment.getTransactionFactory();
            //读已提交，autoCommit=false
            tx = transactionFactory.newTransaction(environment.getDataSource(), TransactionIsolationLevel.READ_COMMITTED, false);
            //构造执行器
            Executor executor = configuration.newExecutor(tx);
            //传入执行器，通过executor执行查询
            return new DefaultSqlSession(configuration, executor);
        } catch (Exception e) {
            try {
                assert tx != null;
                tx.close();
            } catch (SQLException sqlException) {

            }
            throw new RuntimeException("Error opening session.  Cause: " + e);
        }
    }


}
