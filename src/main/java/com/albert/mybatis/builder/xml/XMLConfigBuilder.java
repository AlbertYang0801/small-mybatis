package com.albert.mybatis.builder.xml;

import com.albert.mybatis.builder.BaseBuilder;
import com.albert.mybatis.datasource.DataSourceFactory;
import com.albert.mybatis.io.Resources;
import com.albert.mybatis.mapping.Environment;
import com.albert.mybatis.session.Configuration;
import com.albert.mybatis.transaction.TransactionFactory;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.xml.sax.InputSource;

import javax.sql.DataSource;
import java.io.InputStream;
import java.io.Reader;
import java.util.List;
import java.util.Properties;


/**
 * Mapper.xml解析器
 * 解析mapper的配置文件
 * @author yangjunwei
 * @date 2024/9/23
 */
public class XMLConfigBuilder extends BaseBuilder {

    private Element root;

    public XMLConfigBuilder(Reader reader) {
        // 1. 调用父类初始化Configuration
        super(new Configuration());
        // 2. dom4j 处理 xml
        SAXReader saxReader = new SAXReader();
        try {
            Document document = saxReader.read(new InputSource(reader));
            root = document.getRootElement();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }

    /**
     * 解析配置文件
     * 1. 数据源配置 environment
     * 2. mapper文件配置
     * <p>
     * 类型别名、类型转换、方法映射、插件、对象工厂、对象代理工厂
     *
     * <configuration>
     * <p>
     * <!--    数据源配置   -->
     * <environments default="development">
     * <environment id="development">
     * <transactionManager type="JDBC"/>
     * <dataSource type="DRUID">
     * <property name="driver" value="com.mysql.jdbc.Driver"/>
     * <property name="url" value="jdbc:mysql://127.0.0.1:3306/mybatis?useUnicode=true"/>
     * <property name="username" value="root"/>
     * <property name="password" value="123456"/>
     * </dataSource>
     * </environment>
     * </environments>
     * <p>
     * <!--    映射文件配置   -->
     * <mappers>
     * <mapper resource="mapper/UserMapper.xml"/>
     * </mappers>
     *
     * </configuration>
     *
     * @return
     */
    public Configuration parse() {
        try {
            //解析环境
            environmentsElement(root.element("environments"));
            // 解析mapper配置类的mappers标签
            mapperElement(root.element("mappers"));
        } catch (Exception e) {
            throw new RuntimeException("Error parsing SQL Mapper Configuration. Cause: " + e, e);
        }
        return configuration;
    }

    /**
     * 解析mapper的statement
     * 关键有两步
     * 1.添加mapper到mapperRegister，这样就可以获取mapper的代理类。
     * 2.添加statement到Configuration，这样就可以获取到对应的真实SQL。
     * <p>
     * <!--    映射文件配置   -->
     * <mappers>
     * <mapper resource="mapper/UserMapper.xml"/>
     * </mappers>
     *
     * @param mappers
     * @throws Exception
     */
    private void mapperElement(Element mappers) throws Exception {
        List<Element> mapperList = mappers.elements("mapper");
        for (Element element : mapperList) {
            String resource = element.attributeValue("resource");
            //加载mapper/xxx.mapper
            InputStream resourceAsStream = Resources.getResourceAsStream(resource);

            //解析单个XML


        }

        //List<Element> mapperList = mappers.elements("mapper");
        //for (Element e : mapperList) {
        //    //  mapper/UserMapper.xml
        //    String resource = e.attributeValue("resource");
        //    Reader reader = Resources.getResourceAsReader(resource);
        //    SAXReader saxReader = new SAXReader();
        //    Document document = saxReader.read(new InputSource(reader));
        //    Element root = document.getRootElement();
        //    //命名空间 com.albert.mybatis.test.dao.IUserDao
        //    String namespace = root.attributeValue("namespace");
        //
        //    // SELECT
        //    //TODO 引入策略模式，支持update、delete、insert等标签
        //    List<Element> selectNodes = root.elements("select");
        //    for (Element node : selectNodes) {
        //        //queryUserInfoById
        //        String id = node.attributeValue("id");
        //        String parameterType = node.attributeValue("parameterType");
        //        String resultType = node.attributeValue("resultType");
        //
        //        //SELECT id, userId, userHead, createTime FROM user where id = #{id}
        //
        //        String sql = node.getText();
        //
        //        // ? 匹配
        //        Map<Integer, String> parameter = new HashMap<>();
        //        Pattern pattern = Pattern.compile("(#\\{(.*?)})");
        //        Matcher matcher = pattern.matcher(sql);
        //        for (int i = 1; matcher.find(); i++) {
        //            String g1 = matcher.group(1);
        //            String g2 = matcher.group(2);
        //            parameter.put(i, g2);
        //            sql = sql.replace(g1, "?");
        //        }
        //        //mapper全限类名+方法名 作为mapper的id
        //        String msId = namespace + "." + id;
        //        String nodeName = node.getName();
        //        SqlCommandType sqlCommandType = SqlCommandType.valueOf(nodeName.toUpperCase(Locale.ENGLISH));
        //
        //        // 解析 SQL
        //        BoundSql boundSql = new BoundSql(sql, parameter, parameterType, resultType);
        //
        //        MappedStatement mappedStatement = new MappedStatement.Builder(configuration, msId, sqlCommandType, boundSql).build();
        //        // 添加解析 SQL
        //        configuration.addMappedStatement(mappedStatement);
        //    }
        //
        //    // 注册Mapper映射器
        //    configuration.addMapper(Resources.classForName(namespace));
        //}
    }


    //    <!--    数据源配置   -->
    //<environments default="development">
    //    <environment id="development">
    //        <transactionManager type="JDBC"/>
    //        <dataSource type="DRUID">
    //            <property name="driver" value="com.mysql.jdbc.Driver"/>
    //            <property name="url" value="jdbc:mysql://10.10.102.83:3306/mybatis?useUnicode=true"/>
    //            <property name="username" value="buynow"/>
    //            <property name="password" value="buynow"/>
    //        </dataSource>
    //    </environment>
    //</environments>

    /**
     * @param context
     * @throws Exception
     */
    private void environmentsElement(Element context) throws Exception {
        String environment = context.attributeValue("default");
        List<Element> environmentList = context.elements("environment");
        for (Element e : environmentList) {
            String id = e.attributeValue("id");
            if (environment.equals(id)) {
                // 事务管理器
                TransactionFactory txFactory = (TransactionFactory) typeAliasRegistry.resolveAlias(e.element("transactionManager").attributeValue("type")).newInstance();
                // 数据源
                Element dataSourceElement = e.element("dataSource");
                // dataSource的type
                DataSourceFactory dataSourceFactory = (DataSourceFactory) typeAliasRegistry.resolveAlias(dataSourceElement.attributeValue("type")).newInstance();
                List<Element> propertyList = dataSourceElement.elements("property");
                Properties props = new Properties();
                for (Element property : propertyList) {
                    //TODO 解析${value}这种标签
                    props.setProperty(property.attributeValue("name"), property.attributeValue("value"));
                }
                dataSourceFactory.setProperties(props);
                DataSource dataSource = dataSourceFactory.getDataSource();
                // 构建环境
                Environment environmentBuild = new Environment.Builder()
                        .id(id)
                        .transactionFactory(txFactory)
                        .dataSource(dataSource)
                        .build();
                configuration.setEnvironment(environmentBuild);
            }
        }
    }


}
