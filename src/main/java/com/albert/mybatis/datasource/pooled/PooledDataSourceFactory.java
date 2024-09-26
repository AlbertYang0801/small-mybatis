package com.albert.mybatis.datasource.pooled;

import com.albert.mybatis.datasource.UnpooledDataSource.UnpooledDataSourceFactory;

import javax.sql.DataSource;

/**
 * @author yangjunwei
 * @date 2024/9/24
 */
public class PooledDataSourceFactory extends UnpooledDataSourceFactory {

    public PooledDataSourceFactory() {
        this.dataSource = new PooledDataSource();
    }


    //@Override
    //public DataSource getDataSource() {
    //    PooledDataSource pooledDataSource = new PooledDataSource();
    //    pooledDataSource.setDriver(props.getProperty("driver"));
    //    pooledDataSource.setUrl(props.getProperty("url"));
    //    pooledDataSource.setUsername(props.getProperty("username"));
    //    pooledDataSource.setPassword(props.getProperty("password"));
    //    return pooledDataSource;
    //}



}
