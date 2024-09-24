package com.albert.mybatis.executor;

import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.transaction.Transaction;
import sun.plugin2.main.server.ResultHandler;

import java.util.Collections;
import java.util.List;

/**
 * Simple
 * @author yangjunwei
 * @date 2024/9/24
 */
public class SimpleExecutor extends BaseExecutor{

    public SimpleExecutor(Configuration configuration, Transaction transaction) {
        super(configuration, transaction);
    }

    @Override
    protected <E> List<E> doQuery(MappedStatement ms, Object parameter, ResultHandler resultHandler, BoundSql boundSql) {
        Configuration configuration = ms.getConfiguration();



        return Collections.emptyList();
    }



}
