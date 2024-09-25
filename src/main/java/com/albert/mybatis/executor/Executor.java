package com.albert.mybatis.executor;

import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.session.ResultHandler;
import com.albert.mybatis.transaction.Transaction;

import java.sql.SQLException;
import java.util.List;

/**
 * 执行器
 * 将执行逻辑进行封装拆分
 *
 * @author yangjunwei
 * @date 2024/9/24
 */
public interface Executor {

    ResultHandler NO_RESULT_HANDLER = null;

    <E> List<E> query(MappedStatement ms, Object parameter, ResultHandler resultHandler, BoundSql boundSql);

    Transaction getTransaction();

    void commit(boolean required) throws SQLException;

    void rollback(boolean required) throws SQLException;

    void close(boolean forceRollback) throws SQLException;


}
