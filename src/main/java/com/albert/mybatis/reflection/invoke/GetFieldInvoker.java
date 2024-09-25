package com.albert.mybatis.reflection.invoke;

import java.lang.reflect.Field;

/**
 * get方法的调用器
 * 相当于直接调用get方法
 * @author yangjunwei
 * @date 2024/9/25
 */
public class GetFieldInvoker implements Invoker{

    private Field field;

    public GetFieldInvoker(Field field) {
        this.field = field;
    }

    @Override
    public Object invoke(Object target, Object[] args) throws Exception {
        //返回target的filed属性值
        //Returns the value of the field represented by this {@code Field}
        return field.get(target);
    }

    @Override
    public Class<?> getType() {
        return field.getType();
    }


}
