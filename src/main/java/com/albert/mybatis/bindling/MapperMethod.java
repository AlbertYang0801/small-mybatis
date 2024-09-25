package com.albert.mybatis.bindling;

import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.mapping.SqlCommandType;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.session.SqlSession;

import java.lang.reflect.Method;

/**
 * 映射器方法
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class MapperMethod {

    private final SqlCommand sqlCommand;

    /**
     * 构建mapper的statement
     *
     * @param mapperInterface mapper接口
     * @param method          方法
     * @param configuration
     */
    public MapperMethod(Class<?> mapperInterface, Method method, Configuration configuration) {
        this.sqlCommand = new SqlCommand(configuration, mapperInterface, method);
    }

    /**
     * 策略执行不同类型SQL
     * @param sqlSession
     * @param args
     * @return
     */
    public Object execute(SqlSession sqlSession, Object[] args) {
        Object result = null;
        switch (sqlCommand.getType()) {
            case INSERT:
                break;
            case DELETE:
                break;
            case UPDATE:
                break;
            case SELECT:
                //TODO select
                result = sqlSession.selectOne(sqlCommand.getName(), args);
                break;
            default:
                throw new RuntimeException("Unknown execution method for: " + sqlCommand.getName());
        }
        return result;
    }


    /**
     * SQL指令
     * <select id="xxx></select></select>
     * 解析类型和id
     */
    public static class SqlCommand {

        //mapperName+methodName
        //com.albert.mybatis.test.dao.IUserDao.queryUserInfoById
        private final String name;

        //SELECT
        private final SqlCommandType type;

        public SqlCommand(Configuration configuration, Class<?> mapperInterface, Method method) {
            //1.statementName = mapperName+methodName
            String statementName = mapperInterface.getName() + "." + method.getName();
            MappedStatement mappedStatement = configuration.getMappedStatement(statementName);
            name = mappedStatement.getId();
            type = mappedStatement.getSqlCommandType();
        }

        public String getName() {
            return name;
        }

        public SqlCommandType getType() {
            return type;
        }

    }


}
