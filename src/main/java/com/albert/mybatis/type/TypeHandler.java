package com.albert.mybatis.type;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * @author yangjunwei
 * @date 2024/9/27
 */
public interface TypeHandler<T> {

    /**
     * 设置参数
     *
     * @param ps        预编译statement
     * @param i         参数下标
     * @param parameter 参数
     * @param jdbcType  jdbc类型
     * @throws SQLException
     */
    void setParameter(PreparedStatement ps, int i, T parameter, JdbcType jdbcType) throws SQLException;


}
