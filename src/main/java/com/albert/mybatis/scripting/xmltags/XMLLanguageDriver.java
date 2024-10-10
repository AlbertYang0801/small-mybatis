package com.albert.mybatis.scripting.xmltags;

import com.albert.mybatis.mapping.SqlSource;
import com.albert.mybatis.scripting.LanguageDriver;
import com.albert.mybatis.session.Configuration;
import org.dom4j.Element;

/**
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public class XMLLanguageDriver implements LanguageDriver {

    @Override
    public SqlSource createSqlSource(Configuration configuration, Element script, Class<?> parameterType) {
        //XML脚本构建器解析
        XMLScriptBuilder xmlScriptBuilder = new XMLScriptBuilder(configuration, script, parameterType);

    }


}
