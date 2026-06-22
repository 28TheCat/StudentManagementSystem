package com.wyt.dao;

import com.wyt.util.DbcpUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 管理员数据访问对象
 * 负责管理员信息的数据库操作
 */
public class AdministratorDao {
    /**
     * 数据库连接
     */
    private static Connection connection;

    /**
     * 静态初始化块
     * 在类加载时自动初始化数据库连接
     */
    static {
        try {
            connection = DbcpUtil.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("初始化数据库连接失败", e);
        }
    }

    /**
     * 私有构造方法，防止实例化
     */
    private AdministratorDao() {
    }

    /**
     * 验证管理员登录信息
     *
     * @param id       管理员ID
     * @param password 密码
     * @return 验证通过返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public static boolean validate(String id, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM administrator WHERE id=? AND password=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, id);
            preparedStatement.setString(2, password);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }



    /**
     * 判断管理员是否存在
     *
     * @param id 管理员ID
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public static boolean exist(String id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM administrator WHERE id=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, id);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
