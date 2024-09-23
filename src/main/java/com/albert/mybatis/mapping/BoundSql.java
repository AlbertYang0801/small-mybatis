package com.albert.mybatis.mapping;

import java.util.Map;

/**
 * 绑定的SQL, 是从SqlSource而来，将动态内容都处理完成得到的SQL语句字符串，其中包括?,还有绑定的参数
 * <p>
 * 解析的Mapper里面的方法
 * 未拼成完整的SQL语句，还需要将入参和占位符进行绑定
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class BoundSql {

    /**
     * SQL语句
     */
    private String sql;
    /**
     * 入参集合
     */
    private Map<Integer, String> parameterMappings;
    /**
     * 参数类型
     */
    private String parameterType;
    /**
     * 返回结果类型className
     * Class.forName(boundSql.getResultType())
     */
    private String resultType;

    public BoundSql(String sql, Map<Integer, String> parameterMappings, String parameterType, String resultType) {
        this.sql = sql;
        this.parameterMappings = parameterMappings;
        this.parameterType = parameterType;
        this.resultType = resultType;
    }

    public String getSql() {
        return sql;
    }

    public Map<Integer, String> getParameterMappings() {
        return parameterMappings;
    }

    public String getParameterType() {
        return parameterType;
    }

    public String getResultType() {
        return resultType;
    }


}
