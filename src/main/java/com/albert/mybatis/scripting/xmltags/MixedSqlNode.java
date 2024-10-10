package com.albert.mybatis.scripting.xmltags;

import java.util.List;

/**
 * 混合SQL节点
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public class MixedSqlNode implements SqlNode {

    private List<SqlNode> contents;

    public MixedSqlNode(List<SqlNode> contents) {
        this.contents = contents;
    }

    @Override
    public boolean apply(DynamicContext dynamicContext) {
        contents.forEach(node -> node.apply(dynamicContext));
        return true;
    }


}
