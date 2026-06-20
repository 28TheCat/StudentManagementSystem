package com.wyt.util;

import java.io.InputStream;
import java.util.Properties;

/**
 * 属性文件工具类
 * 用于读取配置文件中的配置信息
 */
public class PropertiesUtil {
    /** 配置文件名 */
    private static final String PROPERTIES_FILE = "filepath.properties";
    /** Properties对象，用于存储配置信息 */
    private static final Properties PROPERTIES = new Properties();

    /**
     * 私有构造方法，防止实例化
     */
    private PropertiesUtil() {
    }

    /**
     * 静态初始化块，加载配置文件
     */
    static {
        try (InputStream is = PropertiesUtil.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据键获取配置值
     * @param key 配置键
     * @return 配置值
     */
    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}