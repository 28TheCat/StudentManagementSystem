package com.wyt.dao;

import com.wyt.domain.Course;
import com.wyt.domain.Grade;
import com.wyt.util.DbcpUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 成绩数据访问对象
 * 负责成绩信息的数据库增删改查操作
 */
public class GradeDao {
    /**
     * 单例实例
     */
    private static GradeDao instance = null;
    /**
     * 数据库连接
     */
    private Connection connection = null;
    private GradeDao gradeDao = null;

    /**
     * 私有构造方法
     *
     * @throws SQLException 数据库连接异常
     */
    private GradeDao() throws SQLException {
        connection = DbcpUtil.getConnection();
    }

    /**
     * 获取单例实例
     *
     * @return GradeDao 实例
     * @throws SQLException 数据库连接异常
     */
    public static GradeDao getInstance() throws SQLException {
        if (instance == null) {
            instance = new GradeDao();
        }
        return instance;
    }

    /**
     * 添加成绩信息
     *
     * @param grade 成绩对象
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int add(Grade grade) throws SQLException {
        String sql = "INSERT INTO grade (s_no, c_no, score) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, grade.getSno());
            preparedStatement.setString(2, grade.getCno());
            preparedStatement.setInt(3, grade.getScore());
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 删除指定学生指定课程的成绩
     *
     * @param sno 学号
     * @param cno 课程号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int delete(String sno, String cno) throws SQLException {
        String sql = "DELETE FROM grade WHERE s_no = ? AND c_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            preparedStatement.setString(2, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 判断指定学生指定课程的成绩是否存在
     *
     * @param sno 学号
     * @param cno 课程号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String sno, String cno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM grade WHERE s_no = ? AND c_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            preparedStatement.setString(2, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /**
     * 删除指定学生的所有成绩（级联删除）
     *
     * @param sno 学号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int deleteAll(String sno) throws SQLException {
        String sql = "DELETE FROM grade WHERE s_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 删除指定课程的所有成绩（级联删除）
     *
     * @param cno 课程号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int deleteByCno(String cno) throws SQLException {
        String sql = "DELETE FROM grade WHERE c_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 更新成绩
     *
     * @param sno   学号
     * @param cno   课程号
     * @param score 新成绩
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int update(String sno, String cno, int score) throws SQLException {
        String sql = "UPDATE grade SET score=? WHERE s_no=? AND c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, score);
            preparedStatement.setString(2, sno);
            preparedStatement.setString(3, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据学号和课程号查询成绩
     *
     * @param sno 学号
     * @param cno 课程号
     * @return 成绩对象，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public Grade queryBySnoAndCno(String sno, String cno) throws SQLException {
        String sql = "SELECT * FROM grade WHERE s_no=? AND c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            preparedStatement.setString(2, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    int score = rs.getInt("score");
                    return new Grade(sno, cno, score);
                }
            }
        }
        return null;
    }

    /**
     * 根据学号查询该学生所有成绩
     *
     * @param sno 学号
     * @return 成绩列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryBySno(String sno) throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "SELECT * FROM grade WHERE s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String cno = rs.getString("c_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(sno, cno, score));
                }
            }
        }
        return result;
    }

    /**
     * 根据课程号查询该课程所有成绩
     *
     * @param cno 课程号
     * @return 成绩列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryByCno(String cno) throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "SELECT * FROM grade WHERE c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String sno = rs.getString("s_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(sno, cno, score));
                }
            }
        }
        return result;
    }

    /**
     * 查询所有成绩信息
     *
     * @return 成绩列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAll() throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "SELECT * FROM grade";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String sno = rs.getString("s_no");
                    String cno = rs.getString("c_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(sno, cno, score));
                }
            }
        }
        return result;
    }

    /**
     * 删除指定教师所开课程的所有成绩（级联删除）
     *
     * @param tno 教师工号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int deleteByTno(String tno) throws SQLException {
        String sql = "DELETE FROM grade WHERE c_no IN (SELECT c_no FROM open WHERE t_no = ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            return preparedStatement.executeUpdate();
        }
    }
}
