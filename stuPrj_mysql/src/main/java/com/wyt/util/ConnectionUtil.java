package com.wyt.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 数据库连接工具类
 * 负责管理数据库连接的获取、关闭以及事务管理
 * 使用ThreadLocal实现线程安全的连接复用
 */
public class ConnectionUtil {
    /**
     * ThreadLocal用于存储当前线程的数据库连接
     * 确保每个线程拥有独立的连接，避免多线程并发问题
     */
    private static ThreadLocal<Connection> threadLocal = new ThreadLocal<>();
    
    /**
     * Properties对象用于存储数据库连接配置信息
     */
    private static Properties properties = new Properties();

    /**
     * 静态初始化块
     * 在类加载时自动执行，负责加载配置文件和注册JDBC驱动
     */
    static {
        try {
            // 从类路径加载sql.properties配置文件
            properties.load(ConnectionUtil.class.getClassLoader().getResourceAsStream("sql.properties"));
            // 注册JDBC驱动
            Class.forName(properties.getProperty("driverClassName"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接
     * 如果当前线程没有连接或连接已关闭，则创建新连接
     * @return 数据库连接对象
     * @throws SQLException 数据库连接异常
     */
    public static Connection getConnection() throws SQLException {
        // 从ThreadLocal获取当前线程的连接
        Connection connection = threadLocal.get();
        // 如果连接为空或已关闭，创建新连接
        if (connection == null || connection.isClosed()) {
            // 从配置文件获取连接参数
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");
            // 创建新连接
            connection = DriverManager.getConnection(url, username, password);
            // 将连接存入ThreadLocal
            threadLocal.set(connection);
        }
        return connection;
    }

    /**
     * 关闭数据库连接
     * 释放资源并清理ThreadLocal中的连接
     */
    public static void close() {
        Connection connection = threadLocal.get();
        if (connection != null) {
            try {
                // 关闭连接
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                // 清理ThreadLocal，防止内存泄漏
                threadLocal.remove();
            }
        }
    }

    /**
     * 开启事务
     * 将连接的自动提交设置为false
     * @throws SQLException 数据库操作异常
     */
    public static void beginTransaction() throws SQLException {
        Connection connection = getConnection();
        if (connection != null) {
            // 关闭自动提交，开启事务
            connection.setAutoCommit(false);
        }
    }

    /**
     * 提交事务
     * @throws SQLException 数据库操作异常
     */
    public static void commit() throws SQLException {
        Connection connection = threadLocal.get();
        if (connection != null) {
            connection.commit();
        }
    }

    /**
     * 回滚事务
     * 当操作失败时调用此方法撤销所有操作
     */
    public static void rollback() {
        Connection connection = threadLocal.get();
        if (connection != null) {
            try {
                connection.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}