package com.albert.mybatis.reflection.invoke;

/**
 * @author yangjunwei
 * @date 2024/9/25
 */
public interface Invoker {

    /**
     * 对象和入参
     *
     * @param target
     * @param args
     * @return
     */
    Object invoke(Object target, Object[] args) throws Exception;

    Class<?> getType();


}
