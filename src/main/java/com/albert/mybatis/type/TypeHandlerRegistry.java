package com.albert.mybatis.type;

import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * 类型处理 注册
 *
 * @author yangjunwei
 * @date 2024/9/27
 */
public class TypeHandlerRegistry {

    //JdbcType的枚举Map
    private final Map<JdbcType, TypeHandler<?>> JDBC_TYPE_HANDLER_MAP = new EnumMap<>(JdbcType.class);
    //类型处理器
    private final Map<Type, Map<JdbcType, TypeHandler<?>>> TYPE_HANDLER_MAP = new HashMap<>();
    //所有类型处理器
    private final Map<Class<?>, TypeHandler<?>> ALL_TYPE_HANDLER_MAP = new HashMap<>();

    public TypeHandlerRegistry() {
    }

    private void registry(Type javaType, JdbcType jdbcType, TypeHandler<?> typeHandler) {
        if (jdbcType != null) {
            Map<JdbcType, TypeHandler<?>> map = TYPE_HANDLER_MAP.computeIfAbsent(javaType, k -> new HashMap<>());
            map.put(jdbcType, typeHandler);
        }
        ALL_TYPE_HANDLER_MAP.put(typeHandler.getClass(), typeHandler);
    }


}
