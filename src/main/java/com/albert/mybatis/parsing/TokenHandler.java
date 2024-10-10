package com.albert.mybatis.parsing;

/**
 * token处理器
 * @author yangjunwei
 * @date 2024/9/30
 */
public interface TokenHandler {

    /**
     * 处理token
     *
     * @param content
     * @return
     */
    String handleToken(String content);


}
