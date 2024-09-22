package com.albert.mybatis.bindling;

import java.util.HashMap;
import java.util.Map;

/**
 * mapper注册器
 * @author yangjunwei
 * @date 2024/9/18
 */
public class MapperRegistry {

    /**
     * 将已添加的映射器代理加入到 HashMap
     * 封装mapper对应的
     */
    private final Map<Class<?>, MapperProxyFactory<?>> knownMappers = new HashMap<>();



}
