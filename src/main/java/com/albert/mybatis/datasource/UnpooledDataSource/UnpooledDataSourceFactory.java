package com.albert.mybatis.datasource.UnpooledDataSource;

import com.albert.mybatis.datasource.DataSourceFactory;
import com.albert.mybatis.reflection.MetaObject;
import com.albert.mybatis.reflection.SystemMetaObject;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * 无池化数据源工厂
 *
 * @author yangjunwei
 * @date 2024/9/24
 */
public class UnpooledDataSourceFactory implements DataSourceFactory {

    protected DataSource dataSource;

    public UnpooledDataSourceFactory() {
        this.dataSource = new UnpooledDataSource();
    }

    @Override
    public void setProperties(Properties properties) {
        //this.props = properties;
        MetaObject metaObject = SystemMetaObject.forObject(dataSource);
        for (Object key : properties.keySet()) {
            String propertyName = (String) key;
            //如果对象包含该属性的set方法
            if (metaObject.hasSetter(propertyName)) {
                String propertyValue = (String) properties.get(propertyName);
                //转换value
                Object convertValue = convertValue(metaObject, propertyName, propertyValue);
                metaObject.setValue(propertyName, convertValue);
            }
        }
    }

    @Override
    public DataSource getDataSource() {
        //UnpooledDataSource unpooledDataSource = new UnpooledDataSource();
        //unpooledDataSource.setDriver(props.getProperty("driver"));
        //unpooledDataSource.setUrl(props.getProperty("url"));
        //unpooledDataSource.setUsername(props.getProperty("username"));
        //unpooledDataSource.setPassword(props.getProperty("password"));
        //return unpooledDataSource;
        return dataSource;
    }

    /**
     * 根据setter的类型,将配置文件中的值强转成相应的类型
     */
    private Object convertValue(MetaObject metaObject, String propertyName, String value) {
        Object convertedValue = value;
        Class<?> targetType = metaObject.getSetterType(propertyName);
        if (targetType == Integer.class || targetType == int.class) {
            convertedValue = Integer.valueOf(value);
        } else if (targetType == Long.class || targetType == long.class) {
            convertedValue = Long.valueOf(value);
        } else if (targetType == Boolean.class || targetType == boolean.class) {
            convertedValue = Boolean.valueOf(value);
        }
        return convertedValue;
    }


}
