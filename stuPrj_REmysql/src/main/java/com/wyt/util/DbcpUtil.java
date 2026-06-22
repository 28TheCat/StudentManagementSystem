package com.wyt.util;

import org.apache.commons.dbcp2.BasicDataSourceFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 数据库连接工具类
 * 基于ThreadLocal实现线程安全的数据库连接管理
 * 提供连接获取、关闭、事务管理等功能
 */
public class DbcpUtil {
    // 线程本地存储：同一线程复用同一个数据库连接
    private static final ThreadLocal<Connection> CONNECTION_LOCAL = new ThreadLocal<>();
    // DBCP连接池单例
    private static DataSource dbcpDataSource;

    // 静态初始化连接池
    static {
        Properties prop = new Properties();
        // 修正路径：src/main/resources下的文件直接 /文件名
        String configPath = "/sql.properties";
        try {
            // 加载配置文件
            prop.load(DbcpUtil.class.getResourceAsStream(configPath));
            // 创建连接池
            dbcpDataSource = BasicDataSourceFactory.createDataSource(prop);
            System.out.println("DBCP连接池初始化成功");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("加载数据库连接池配置失败，路径：" + configPath, e);
        }
    }

    /**
     * 获取当前线程绑定的数据库连接
     * @return Connection
     * @throws SQLException 数据库异常
     */
    public static Connection getConnection() throws SQLException {
        // 前置校验：连接池初始化失败直接抛异常
        if (dbcpDataSource == null) {
            throw new SQLException("数据库连接池未初始化，请检查配置文件");
        }
        Connection conn = CONNECTION_LOCAL.get();
        // 连接不存在 或 已关闭，则新建
        if (conn == null || conn.isClosed()) {
            conn = dbcpDataSource.getConnection();
            CONNECTION_LOCAL.set(conn);
        }
        return conn;
    }

    /**
     * 关闭当前线程连接，并清空ThreadLocal缓存
     */
    public static void closeConnection() {
        Connection conn = CONNECTION_LOCAL.get();
        if (conn != null) {
            try {
                if (!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                // 无论关闭成功与否，必须清空线程缓存，防止内存泄漏
                CONNECTION_LOCAL.remove();
            }
        }
    }

    // ===================== 新增事务工具方法 =====================
    /**
     * 开启事务（关闭自动提交）
     */
    public static void startTransaction() throws SQLException {
        Connection conn = getConnection();
        conn.setAutoCommit(false);
    }

    /**
     * 提交事务
     */
    public static void commit() throws SQLException {
        Connection conn = getConnection();
        conn.commit();
    }

    /**
     * 回滚事务
     */
    public static void rollback() {
        Connection conn = CONNECTION_LOCAL.get();
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
