package com.albert.mybatis.test;

import com.albert.mybatis.io.Resources;
import com.albert.mybatis.session.SqlSession;
import com.albert.mybatis.session.SqlSessionFactory;
import com.albert.mybatis.session.SqlSessionFactoryBuilder;
import com.albert.mybatis.test.dao.IUserDao;
import com.albert.mybatis.test.entity.User;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;

/**
 * @author yangjunwei
 * @date 2024/9/18
 */
public class TestProxy {

    Logger logger = LoggerFactory.getLogger(TestProxy.class);

    @Test
    public void testProxy(){
        //代理mapper
//        MapperProxyFactory<IUserDao> mapperProxyFactory = new MapperProxyFactory<>(IUserDao.class);
//
//        Map<String,String> sqlSessionMap = new HashMap<>();
//        sqlSessionMap.put("com.albert.mybatis.test.dao.IUserDao.queryUserName","模拟SQL执行");
//
//        //这里实际上调用的是代理类的逻辑
//        IUserDao iUserDao = mapperProxyFactory.newInstance(sqlSessionMap);
//        String result = iUserDao.queryUserName();
//        System.out.println(result);
    }

    @Test
    public void test_MapperProxyFactory() {
        //// 1. 注册 Mapper
        //MapperRegistry registry = new MapperRegistry();
        //registry.addMappers("com.albert.mybatis.test.dao");
        //
        //// 2. 从 SqlSession 工厂获取 Session
        //SqlSessionFactory sqlSessionFactory = new DefaultSqlSessionFactory(registry);
        //SqlSession sqlSession = sqlSessionFactory.openSession();
        //
        //// 3. 获取映射器对象
        ////获取的是代理后的对象
        //IUserDao userDao = sqlSession.getMapper(IUserDao.class);
        //
        //// 4. 测试验证
        //String res = userDao.queryUserName("10001");
        //logger.info("测试结果：{}", res);
    }

    @Test
    public void test_SqlSessionFactory() throws IOException {
        // 1. 从SqlSessionFactory中获取SqlSession
        Reader reader = Resources.getResourceAsReader("mybatis-config-datasource.xml");
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 2. 获取映射器对象
        IUserDao userDao = sqlSession.getMapper(IUserDao.class);

        // 3. 测试验证
        User user = userDao.queryUserInfoById("10001");
        logger.info("测试结果：{}", user.toString());
    }

    @Test
    public void testDataSourcePool() throws IOException {
        // 1. 从SqlSessionFactory中获取SqlSession
        Reader reader = Resources.getResourceAsReader("mybatis-config-datasource.xml");
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 2. 获取映射器对象
        IUserDao userDao = sqlSession.getMapper(IUserDao.class);

        // 3. 测试验证
        for (int i = 0; i < 50; i++) {
            User user = userDao.queryUserInfoById("10001");
            logger.info("测试结果：{}", user.toString());
        }
    }



}
