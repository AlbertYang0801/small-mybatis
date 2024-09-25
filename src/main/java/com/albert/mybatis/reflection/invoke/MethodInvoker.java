package com.albert.mybatis.reflection.invoke;

import java.lang.reflect.Method;

/**
 * 方法反射
 *
 * @author yangjunwei
 * @date 2024/9/25
 */
public class MethodInvoker implements Invoker {

    private Class<?> aClass;

    private Method method;

    public MethodInvoker(Method method) {
        this.method = method;
        //如果只有一个参数，返回入参类型
        if (method.getParameterTypes().length == 1) {
            this.aClass = method.getParameterTypes()[0];
        } else {
            //默认返回return类型
            this.aClass = method.getReturnType();
        }
    }

    @Override
    public Object invoke(Object target, Object[] args) throws Exception {
        return method.invoke(target, args);
    }

    @Override
    public Class<?> getType() {
        return aClass;
    }


}
