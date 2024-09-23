package com.albert.mybatis.test.dao;

/**
 * @author yangjunwei
 * @date 2024/9/18
 */
public interface IUserDao {

    String queryUserName(String userId);

    String queryUserInfoById(String uId);


}
