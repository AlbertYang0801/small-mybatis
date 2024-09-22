package com.albert.mybatis.bindling;

import cn.hutool.core.lang.ClassScanner;
import com.albert.mybatis.session.SqlSession;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * mapper注册器
 *
 * @author yangjunwei
 * @date 2024/9/18
 */
public class MapperRegistry {

    /**
     * 将已添加的映射器代理加入到 HashMap
     * 封装mapper对应的
     */
    private final Map<Class<?>, MapperProxyFactory<?>> knownMappers = new HashMap<>();


    public <T> T getMapper(Class<T> type, SqlSession session) {
        MapperProxyFactory<?> mapperProxyFactory = knownMappers.get(type);
        if (mapperProxyFactory == null) {
            throw new RuntimeException("Type " + type + " is not known to the MapperRegistry.");
        }
        try {
            return (T) mapperProxyFactory.newInstance(session);
        } catch (Exception e) {
            throw new RuntimeException("Error getting mapper instance. Cause: " + e, e);
        }
    }

    public <T> void addMapper(Class<T> type) {
        /**
         * mapper必须是接口才能注册
         */
        if (type.isInterface()) {
            if (hasMapper(type)) {
                throw new RuntimeException("Type " + type + " is already known to the MapperRegistry.");
            }
            //value是mapper代理类的工厂，通过该工厂可以获取mapper的代理类
            knownMappers.put(type,new MapperProxyFactory<>(type));
        }
    }

    /**
     * 扫描Mapper
     *
     * @param packageName
     */
    public void addMappers(String packageName) {
        // 扫描class
        Set<Class<?>> mapperSet = ClassScanner.scanPackage(packageName);
        for (Class<?> aClass : mapperSet) {
            addMapper(aClass);
        }
    }

    public <T> boolean hasMapper(Class<T> type) {
        return knownMappers.containsKey(type);
    }


}
