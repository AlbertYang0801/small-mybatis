package com.albert.mybatis.test;

import com.albert.mybatis.bindling.MapperProxyFactory;
import com.albert.mybatis.test.dao.IUserDao;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * @author yangjunwei
 * @date 2024/9/18
 */
public class TestProxy {

    @Test
    public void testProxy(){
        //代理mapper
        MapperProxyFactory<IUserDao> mapperProxyFactory = new MapperProxyFactory<>(IUserDao.class);

        Map<String,String> sqlSessionMap = new HashMap<>();
        sqlSessionMap.put("com.albert.mybatis.test.dao.IUserDao.queryUserName","模拟SQL执行");

        //这里实际上调用的是代理类的逻辑
        IUserDao iUserDao = mapperProxyFactory.newInstance(sqlSessionMap);
        String result = iUserDao.queryUserName();
        System.out.println(result);
    }


}
