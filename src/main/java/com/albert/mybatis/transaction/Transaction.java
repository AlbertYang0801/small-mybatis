package com.albert.mybatis.transaction;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * 事务管理模版
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public interface Transaction {

    Connection getConnection() throws SQLException;

    /**
     * 提交事务
     * @throws SQLException
     */
    void commit() throws SQLException;

    /**
     * 回滚事务
     * @throws SQLException
     */
    void rollback() throws SQLException;

    /**
     * 关闭事务
     * @throws SQLException
     */
    void close() throws SQLException;


}
