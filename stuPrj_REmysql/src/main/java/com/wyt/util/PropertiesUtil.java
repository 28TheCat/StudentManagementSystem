package com.wyt.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 配置文件工具类
 * 负责加载和管理应用配置文件，提供配置项的读取方法
 */
public class PropertiesUtil {
    private static Properties properties = new Properties();
    static {
        try {
            properties.load(PropertiesUtil.class.
                    getResourceAsStream("/resources/preference.properties"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}

