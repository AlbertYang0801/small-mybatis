package com.albert.mybatis.executor.resultset;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.concurrent.Executors;

/**
 * 结果集处理器
 *
 * @author yangjunwei
 * @date 2024/9/24
 */
public interface ResultSetHandler {

    /**
     * 处理查询结果集
     * @param statement
     * @return
     * @param <E>
     * @throws SQLException
     */
    <E> List<E> handleResultSets(Statement statement) throws SQLException;


}
