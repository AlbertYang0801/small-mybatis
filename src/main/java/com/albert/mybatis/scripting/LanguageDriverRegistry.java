package com.albert.mybatis.scripting;

import java.util.HashMap;
import java.util.Map;

/**
 * 脚本语言注册器
 *
 * @author yangjunwei
 * @date 2024/9/30
 */
public class LanguageDriverRegistry {

    private final Map<Class<?>, LanguageDriver> LANGUAGE_DRIVER_MAP = new HashMap<>();

    private Class<?> defaultDriverClass;

    public void register(Class<?> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("null is not a valid Language Driver");
        }
        //判断class是否是LanguageDriver类或者子类
        if (!LanguageDriver.class.isAssignableFrom(cls)) {
            throw new RuntimeException(cls.getName() + " does not implements " + LanguageDriver.class.getName());
        }
        LanguageDriver languageDriver = LANGUAGE_DRIVER_MAP.get(cls);
        //未注册过
        if (languageDriver == null) {
            try {
                //单例模式，一个class只允许一个languageDriver
                languageDriver = (LanguageDriver) cls.newInstance();
                LANGUAGE_DRIVER_MAP.put(cls, languageDriver);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load language driver for " + cls.getName(), ex);
            }
        }
    }

    public LanguageDriver getDriver(Class<?> cls){
        return LANGUAGE_DRIVER_MAP.get(cls);
    }

    public LanguageDriver getDefaultDriver() {
        return getDriver(getDefaultDriverClass());
    }

    public Class<?> getDefaultDriverClass() {
        return defaultDriverClass;
    }

    //Configuration()有调用，默认的为XMLLanguageDriver
    public void setDefaultDriverClass(Class<?> defaultDriverClass) {
        register(defaultDriverClass);
        //默认DriverClass
        this.defaultDriverClass = defaultDriverClass;
    }


}
