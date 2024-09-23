package com.albert.mybatis.datasource;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * 数据源工厂
 * @author yangjunwei
 * @date 2024/9/23
 */
public interface DataSourceFactory {

    void setProperties(Properties properties);

    DataSource getDataSource();


}
