package com.albert.mybatis.scripting.xmltags;

import com.albert.mybatis.builder.BaseBuilder;
import com.albert.mybatis.mapping.SqlSource;
import com.albert.mybatis.scripting.defaults.RawSqlSource;
import com.albert.mybatis.session.Configuration;
import org.dom4j.Element;

import java.util.ArrayList;
import java.util.List;

/**
 * XML脚本构建器
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public class XMLScriptBuilder extends BaseBuilder {

    private Element element;

    private boolean isDynamic;

    private Class<?> parameterType;

    public XMLScriptBuilder(Configuration configuration, Element element, Class<?> parameterType) {
        super(configuration);
        this.element = element;
        this.parameterType = parameterType;
    }

    public SqlSource parseScriptNode() {
        List<SqlNode> sqlNodes = parseDynamicTags(element);
        MixedSqlNode rootSqlNode = new MixedSqlNode(sqlNodes);
        return new RawSqlSource(configuration, rootSqlNode, parameterType);
    }

    List<SqlNode> parseDynamicTags(Element element) {
        List<SqlNode> contents = new ArrayList<>();
        //获取SQL
        String data = element.getText();
        contents.add(new StaticTextSqlNode(data));
        return contents;
    }


}
