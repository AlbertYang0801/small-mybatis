package com.albert.mybatis.session.defaults;

import com.albert.mybatis.mapping.BoundSql;
import com.albert.mybatis.mapping.Environment;
import com.albert.mybatis.mapping.MappedStatement;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.session.SqlSession;

import java.lang.reflect.Method;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 默认SqlSession实现类
 *
 * @author Albert.Yang
 * @date 2024/9/22 22:36
 */
public class DefaultSqlSession implements SqlSession {

    /**
     * 所有配置相关，Mapper、SQL、数据源都在configuration中
     */
    private Configuration configuration;

    public DefaultSqlSession(Configuration mapperRegistry) {
        this.configuration = mapperRegistry;
    }

    @Override
    public <T> T selectOne(String statement) {
        return (T) ("你被代理了！" + statement);
    }

    @Override
    public <T> T selectOne(String statement, Object parameter) {
        try {
            MappedStatement mappedStatement = configuration.getMappedStatement(statement);
            //数据源环境
            Environment environment = configuration.getEnvironment();
            Connection connection = environment.getDataSource().getConnection();

            BoundSql boundSql = mappedStatement.getBoundSql();
            //TODO 未动态拼接后的SQL select * from user where id = ?
            PreparedStatement preparedStatement = connection.prepareStatement(boundSql.getSql());
            preparedStatement.setLong(1, Long.parseLong(((Object[]) parameter)[0].toString()));
            ResultSet resultSet = preparedStatement.executeQuery();
            //解析返回结果
            List<T> objects = resultSet2Obj(resultSet, Class.forName(boundSql.getResultType()));
            if(objects.size() > 0){
                return objects.get(0);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private <T> List<T> resultSet2Obj(ResultSet resultSet, Class<?> clazz) {
        List<T> list = new ArrayList<>();
        try {
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            // 每次遍历行值
            while (resultSet.next()) {
                T obj = (T) clazz.newInstance();
                for (int i = 1; i <= columnCount; i++) {
                    Object value = resultSet.getObject(i);
                    String columnName = metaData.getColumnName(i);
                    //拼接setMethod，比如 name-> setName
                    String setMethod = "set" + columnName.substring(0, 1).toUpperCase() + columnName.substring(1);
                    Method method;
                    //方法名和入参反射获取method
                    if (value instanceof Timestamp) {
                        method = clazz.getMethod(setMethod, Date.class);
                    } else {
                        method = clazz.getMethod(setMethod, value.getClass());
                    }
                    //手动反射调用setXX方法为对象赋值
                    method.invoke(obj, value);
                }
                list.add(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public <T> T getMapper(Class<T> type) {
        return configuration.getMapper(type, this);
    }

    @Override
    public Configuration getConfiguration() {
        return configuration;
    }


}
