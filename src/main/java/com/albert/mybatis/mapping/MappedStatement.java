package com.albert.mybatis.mapping;

import com.albert.mybatis.session.Configuration;

/**
 * 映射语句类
 *
 *     <select id="selectByType" resultMap="BaseResultMap">
 *         select * from `integrate_extension`
 *         where type = #{type} and is_enable = 1
 *         limit 1
 *     </select>
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class MappedStatement {

    private Configuration configuration;

    //mapperName+methodName
    //com.albert.mybatis.test.dao.IUserDao.queryUserInfoById
    private String id;

    /**
     * SQL类型 SELECT
     */
    private SqlCommandType sqlCommandType;

    private SqlSource sqlSource;

    Class<?> resultType;

    MappedStatement() {
        // constructor disabled
    }

    /**
     * 建造者
     */
    public static class Builder {

        private MappedStatement mappedStatement = new MappedStatement();

        public Builder(Configuration configuration, String id, SqlCommandType sqlCommandType, SqlSource sqlSource, Class<?> resultType) {
            mappedStatement.configuration = configuration;
            mappedStatement.id = id;
            mappedStatement.sqlCommandType = sqlCommandType;
            mappedStatement.sqlSource = sqlSource;
            mappedStatement.resultType = resultType;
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

    public SqlSource getSqlSource() {
        return sqlSource;
    }

    public Class<?> getResultType() {
        return resultType;
    }


}
