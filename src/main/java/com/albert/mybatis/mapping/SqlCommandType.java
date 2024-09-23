package com.albert.mybatis.mapping;

/**
 * SQL操作类型
 * @author yangjunwei
 * @date 2024/9/23
 */
public enum SqlCommandType {

    /**
     * 未知
     */
    UNKNOWN,
    /**
     * 插入
     */
    INSERT,
    /**
     * 更新
     */
    UPDATE,
    /**
     * 删除
     */
    DELETE,
    /**
     * 查找
     */
    SELECT;


}
