package com.albert.mybatis.scripting.xmltags;

/**
 * 静态文本SQL节点
 * @author yangjunwei
 * @date 2024/9/30
 */
public class StaticTextSqlNode implements SqlNode{

    private String text;

    public StaticTextSqlNode(String text) {
        this.text = text;
    }

    @Override
    public boolean apply(DynamicContext dynamicContext) {
        dynamicContext.appendSql(text);
        return true;
    }


}
