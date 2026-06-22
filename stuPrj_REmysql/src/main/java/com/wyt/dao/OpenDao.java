package com.wyt.dao;

import com.wyt.util.DbcpUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 开课数据访问对象
 * 负责教师开课信息的数据库操作，维护教师与课程的关联关系
 */
public class OpenDao {
    /**
     * 单例实例
     */
    private static OpenDao instance = null;
    /**
     * 数据库连接
     */
    private Connection connection = null;

    /**
     * 私有构造方法
     *
     * @throws SQLException 数据库连接异常
     */
    private OpenDao() throws SQLException {
        connection = DbcpUtil.getConnection();
    }

    /**
     * 获取单例实例
     *
     * @return OpenDao 实例
     * @throws SQLException 数据库连接异常
     */
    public static OpenDao getInstance() throws SQLException {
        if (instance == null) {
            instance = new OpenDao();
        }
        return instance;
    }

    /**
     * 添加开课信息
     *
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int add(String tno, String cno) throws SQLException {
        String sql = "INSERT INTO open(t_no, c_no) VALUES(?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            preparedStatement.setString(2, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 删除开课信息
     *
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int delete(String tno, String cno) throws SQLException {
        String sql = "DELETE FROM open WHERE t_no = ? AND c_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            preparedStatement.setString(2, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 判断指定教师是否已开设指定课程
     *
     * @param tno 教师工号
     * @param cno 课程号
     * @return 已开课返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String tno, String cno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM open WHERE t_no=? AND c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            preparedStatement.setString(2, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    /**
     * 获取指定教师的开课数量
     *
     * @param tno 教师工号
     * @return 开课数量
     * @throws SQLException 数据库操作异常
     */
    public int getOpenedCountByTno(String tno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM open WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    /**
     * 获取指定课程的开课教师数量
     *
     * @param cno 课程号
     * @return 开课教师数量
     * @throws SQLException 数据库操作异常
     */
    public int getOpenedCountByCno(String cno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM open WHERE c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    /**
     * 获取所有已开课的课程号列表
     *
     * @return 课程号列表
     * @throws SQLException 数据库操作异常
     */
    public List<String> getOpenedCnos() throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT DISTINCT c_no FROM open";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    result.add(rs.getString("c_no"));
                }
            }
        }
        return result;
    }

    /**
     * 获取所有已开课的教师工号列表
     *
     * @return 教师工号列表
     * @throws SQLException 数据库操作异常
     */
    public List<String> getOpenedTnos() throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT DISTINCT t_no FROM open";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    result.add(rs.getString("t_no"));
                }
            }
        }
        return result;
    }

    /**
     * 获取指定教师开设的所有课程号列表
     *
     * @param tno 教师工号
     * @return 课程号列表
     * @throws SQLException 数据库操作异常
     */
    public List<String> getCnosByTno(String tno) throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT c_no FROM open WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    result.add(rs.getString("c_no"));
                }
            }
        }
        return result;
    }

    /**
     * 获取指定课程的所有开课教师工号列表
     *
     * @param cno 课程号
     * @return 教师工号列表
     * @throws SQLException 数据库操作异常
     */
    public List<String> getTnosByCno(String cno) throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT t_no FROM open WHERE c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    result.add(rs.getString("t_no"));
                }
            }
        }
        return result;
    }

    /**
     * 删除指定教师的所有开课信息（级联删除）
     *
     * @param tno 教师工号
     * @return 删除成功返回true
     * @throws SQLException 数据库操作异常
     */
    public boolean deleteByTno(String tno) throws SQLException {
        String sql = "DELETE FROM open WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            preparedStatement.executeUpdate();
            return true;
        }
    }
}
