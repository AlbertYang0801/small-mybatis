package com.albert.mybatis.session.defaults;

import com.albert.mybatis.bindling.MapperRegistry;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.session.SqlSession;
import com.albert.mybatis.session.SqlSessionFactory;

/**
 * @author Albert.Yang
 * @date 2024/9/22 22:43
 */
public class DefaultSqlSessionFactory implements SqlSessionFactory {

    private final Configuration configuration;

    public DefaultSqlSessionFactory(Configuration configuration){
        this.configuration = configuration;
    }

    @Override
    public SqlSession openSession() {
        return new DefaultSqlSession(configuration);
    }


}
