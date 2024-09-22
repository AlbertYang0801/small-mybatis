package com.albert.mybatis.bindling;

import com.albert.mybatis.session.SqlSession;

import java.lang.reflect.Proxy;
import java.util.Map;

/**
 * 代理类按照 mapperName+methodName作为key存在factory里面
 *
 * @author yangjunwei
 * @date 2024/9/18
 */
public class MapperProxyFactory<T> {

    /**
     * mapeer接口
     */
    private final Class<T> mapperInterface;

    public MapperProxyFactory(Class<T> mapperInterface) {
        this.mapperInterface = mapperInterface;
    }

    /**
     * 采用简单工厂方法，提供mapper的代理类，减少代理逻辑的重复创建
     *
     * @param session
     * @return
     */
    public T newInstance(SqlSession session) {
        MapperProxy<T> tMapperProxy = new MapperProxy<>(session, mapperInterface);
        //创建代理类
        //mapperInterface.getClassLoader() 类加载器
        //new Class[]{mapperInterface} 代理类需要实现的接口
        return (T) Proxy.newProxyInstance(mapperInterface.getClassLoader(), new Class[]{mapperInterface}, tMapperProxy);
    }


}
