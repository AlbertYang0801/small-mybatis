package com.albert.mybatis.test.dao;

import com.albert.mybatis.test.entity.User;

/**
 * @author yangjunwei
 * @date 2024/9/18
 */
public interface IUserDao {

    String queryUserName(String userId);

    User queryUserInfoById(String uId);


}
