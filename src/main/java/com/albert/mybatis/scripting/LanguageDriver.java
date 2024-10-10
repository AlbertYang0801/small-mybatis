package com.albert.mybatis.scripting;

import com.albert.mybatis.mapping.SqlSource;
import com.albert.mybatis.session.Configuration;
import org.dom4j.Element;


/**
 * 脚本语言驱动
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public interface LanguageDriver {

    SqlSource createSqlSource(Configuration configuration, Element script, Class<?> parameterType);


}
