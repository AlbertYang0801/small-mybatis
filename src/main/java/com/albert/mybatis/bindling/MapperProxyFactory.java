package com.albert.mybatis.bindling;

import com.albert.mybatis.session.SqlSession;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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

    /**
     * 公共methodCache
     */
    private Map<Method, MapperMethod> methodCache = new ConcurrentHashMap<>();


    public MapperProxyFactory(Class<T> mapperInterface) {
        this.mapperInterface = mapperInterface;
    }

    public Map<Method, MapperMethod> getMethodCache() {
        return methodCache;
    }

    /**
     * 采用简单工厂方法，提供mapper的代理类，减少代理逻辑的重复创建
     *
     * @param session
     * @return
     */
    public T newInstance(SqlSession session) {
        MapperProxy<T> tMapperProxy = new MapperProxy<>(session, mapperInterface, methodCache);
        //创建代理类
        //mapperInterface.getClassLoader() 类加载器
        //new Class[]{mapperInterface} 代理类需要实现的接口
        return (T) Proxy.newProxyInstance(mapperInterface.getClassLoader(), new Class[]{mapperInterface}, tMapperProxy);
    }


}
