package com.albert.mybatis.session;

import com.albert.mybatis.builder.xml.XMLConfigBuilder;
import com.albert.mybatis.session.defaults.DefaultSqlSessionFactory;

import java.io.Reader;

/**
 * @author yangjunwei
 * @date 2024/9/23
 */
public class SqlSessionFactoryBuilder {

    /**
     * 入口IO
     * @param reader
     * @return
     */
    public SqlSessionFactory build(Reader reader){
        XMLConfigBuilder xmlConfigBuilder = new XMLConfigBuilder(reader);
        return build(xmlConfigBuilder.parse());
    }


    public SqlSessionFactory build(Configuration configuration){
        return new DefaultSqlSessionFactory(configuration);
    }


}
