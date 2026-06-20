package com.wyt.util;

import java.io.InputStream;
import java.util.Properties;

public class PropertiesUtil {
    private static final String FILEPATH_PROPERTIES = "filepath.properties";
    private static final String SQL_PROPERTIES = "sql.properties";
    private static final Properties PROPERTIES = new Properties();

    private PropertiesUtil() {
    }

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

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}