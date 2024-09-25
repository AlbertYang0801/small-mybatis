package com.albert.mybatis.reflection.invoke;

import java.lang.reflect.Field;

/**
 * set方法调用器
 * 相当于调用set方法赋值
 *
 * @author yangjunwei
 * @date 2024/9/25
 */
public class SetFieldInvoker implements Invoker {

    private Field field;

    public SetFieldInvoker(Field field) {
        this.field = field;
    }

    @Override
    public Object invoke(Object target, Object[] args) throws Exception {
        //直接为target进行属性赋值
        field.set(target, args[0]);
        return null;
    }

    @Override
    public Class<?> getType() {
        return field.getType();
    }


}
