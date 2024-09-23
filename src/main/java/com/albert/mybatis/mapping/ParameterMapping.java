package com.albert.mybatis.mapping;


import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.type.JdbcType;

/**
 * 参数映射器
 *
 * @author yangjunwei
 * @date 2024/9/23
 */
public class ParameterMapping {


    //<resultMap id="BaseResultMap" type="org.vlis.apm.alarm.entity.AlarmGroupDO" >
    //    <id column="id" property="id" jdbcType="INTEGER" />
    //    <result column="service" property="service" jdbcType="VARCHAR" />
    //    <result column="fp" property="fp" jdbcType="VARCHAR" />
    //</resultMap>

    private Configuration configuration;

    private String property;

    private Class<?> javaType = Object.class;

    private JdbcType jdbcType;

    public ParameterMapping() {

    }

    public static class Builder {

        private ParameterMapping parameterMapping = new ParameterMapping();

        public Builder(Configuration configuration, String property) {
            parameterMapping.configuration = configuration;
            parameterMapping.property = property;
        }

        public Builder javaType(Class<?> javaType) {
            parameterMapping.javaType = javaType;
            return this;
        }

        public Builder jdbcType(JdbcType jdbcType) {
            parameterMapping.jdbcType = jdbcType;
            return this;
        }

        public ParameterMapping build() {
            return parameterMapping;
        }
    }

    public Configuration getConfiguration() {
        return configuration;
    }

    public String getProperty() {
        return property;
    }

    public Class<?> getJavaType() {
        return javaType;
    }

    public JdbcType getJdbcType() {
        return jdbcType;
    }


}
