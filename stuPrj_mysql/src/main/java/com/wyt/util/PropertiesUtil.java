package com.wyt.util;

import java.io.InputStream;
import java.util.Properties;

/**
 * 配置文件工具类
 * 负责加载和管理应用配置文件，提供统一的配置获取接口
 */
public class PropertiesUtil {
    /** 文件路径配置文件名称 */
    private static final String FILEPATH_PROPERTIES = "filepath.properties";
    
    /** 数据库连接配置文件名称 */
    private static final String SQL_PROPERTIES = "sql.properties";
    
    /** 全局Properties对象，存储所有配置信息 */
    private static final Properties PROPERTIES = new Properties();

    /**
     * 私有构造方法，防止实例化
     */
    private PropertiesUtil() {
    }

    /**
     * 静态初始化块
     * 在类加载时自动执行，负责加载所有配置文件
     */
    static {
        try (InputStream is = PropertiesUtil.class.getClassLoader().getResourceAsStream(FILEPATH_PROPERTIES)) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try (InputStream is = PropertiesUtil.class.getClassLoader().getResourceAsStream(SQL_PROPERTIES)) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据键名获取配置值
     *
     * @param key 配置键名
     * @return 配置值，不存在返回null
     */
    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}