package com.albert.mybatis.mapping;

import com.albert.mybatis.session.Configuration;

/**
 * 映射语句类
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class MappedStatement {

    //<select id="selectByType" resultMap="BaseResultMap">
    //    select * from `integrate_extension`
    //    where type = #{type} and is_enable = 1
    //    limit 1
    //</select>

    private Configuration configuration;

    //mapperName+methodName
    //com.albert.mybatis.test.dao.IUserDao.queryUserInfoById
    private String id;

    /**
     * SQL类型 SELECT
     */
    private SqlCommandType sqlCommandType;

    /**
     * mapper的方法，未完善前的SQL语句
     */
    private BoundSql boundSql;

    MappedStatement() {
        // constructor disabled
    }

    /**
     * 建造者
     */
    public static class Builder {

        private MappedStatement mappedStatement = new MappedStatement();

        public Builder(Configuration configuration, String id, SqlCommandType sqlCommandType, BoundSql boundSql) {
            mappedStatement.configuration = configuration;
            mappedStatement.id = id;
            mappedStatement.sqlCommandType = sqlCommandType;
            mappedStatement.boundSql = boundSql;
        }

        public MappedStatement build() {
            assert mappedStatement.configuration != null;
            assert mappedStatement.id != null;
            return mappedStatement;
        }

    }

    public Configuration getConfiguration() {
        return configuration;
    }

    public String getId() {
        return id;
    }

    public SqlCommandType getSqlCommandType() {
        return sqlCommandType;
    }

    public BoundSql getBoundSql() {
        return boundSql;
    }


}
