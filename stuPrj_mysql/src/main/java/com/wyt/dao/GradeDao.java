package com.wyt.dao;

import com.wyt.domain.Grade;
import com.wyt.util.ConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 成绩数据访问对象
 * 负责成绩数据的持久化操作，包括增删改查和级联操作
 */
public class GradeDao {
    /** 单例实例，保证整个应用中只有一个GradeDao对象 */
    private static GradeDao gradeDao = null;
    
    /** 数据库连接对象，用于执行SQL操作 */
    private Connection connection = null;

    /**
     * 私有构造方法，初始化数据库连接
     * 通过ConnectionUtil获取数据库连接
     *
     * @throws SQLException 数据库连接异常
     */
    public GradeDao() throws SQLException {
        connection = ConnectionUtil.getConnection();
    }

    /**
     * 获取GradeDao的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     * 使用synchronized保证线程安全
     *
     * @return GradeDao的单例实例
     * @throws SQLException 创建实例时的数据库连接异常
     */
    public static synchronized GradeDao getInstance() throws SQLException {
        if (gradeDao == null) {
            gradeDao = new GradeDao();
        }
        return gradeDao;
    }


    /**
     * 添加成绩记录
     * 使用预编译语句执行INSERT操作，防止SQL注入
     *
     * @param grade 成绩对象，包含学号、课程号、分数信息
     * @return 受影响的行数，成功返回1，失败返回0
     * @throws SQLException 数据库操作异常
     */
    public int add(Grade grade) throws SQLException {
        String sql = "insert into grade(c_no,s_no,score) values(?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, grade.getCno());
            preparedStatement.setString(2, grade.getSno());
            preparedStatement.setInt(3, grade.getScore());
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据学号删除所有成绩记录（级联删除）
     * 当删除学生时，需要同时删除该学生的所有成绩
     *
     * @param sno 学号，用于定位要删除的成绩记录
     * @return 受影响的行数，成功删除返回删除的记录数，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int deleteAll(String sno) throws SQLException {
        String sql = "delete from grade where s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据课程号删除成绩记录（级联删除）
     * 当删除课程时，需要同时删除该课程的所有成绩
     *
     * @param cno 课程号，用于定位要删除的成绩记录
     * @return 受影响的行数，成功删除返回删除的记录数，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int deleteByCno(String cno) throws SQLException {
        String sql = "delete from grade where c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据学号和课程号删除成绩记录
     *
     * @param sno 学号，用于定位要删除的成绩记录
     * @param cno 课程号，用于定位要删除的成绩记录
     * @return 受影响的行数，成功删除返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int deleteBySnoAndCno(String sno, String cno) throws SQLException {
        String sql = "delete from grade where s_no=? and c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            preparedStatement.setString(2, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 更新成绩信息
     * 根据学号和课程号定位成绩记录并更新分数
     *
     * @param grade 包含更新信息的成绩对象
     * @return 受影响的行数，成功更新返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int update(Grade grade) throws SQLException {
        String sql = "update grade set score=? where s_no=? and c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, grade.getScore());
            preparedStatement.setString(2, grade.getSno());
            preparedStatement.setString(3, grade.getCno());
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 查询所有成绩记录
     * 使用预编译语句执行SELECT操作，查询所有成绩记录
     *
     * @return 所有成绩列表，未找到返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAll() throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "select * from grade";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String studentNo = rs.getString("s_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(studentNo, courseNo, score));
                }
            }
        }
        return result;
    }

    /**
     * 根据学号查询成绩列表
     * 使用预编译语句执行SELECT操作，查询指定学生的所有成绩记录
     *
     * @param sno 学号，用于定位要查询的学生成绩记录
     * @return 该学生的成绩列表，未找到返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryBySno(String sno) throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "select * from grade where s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String studentNo = rs.getString("s_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(studentNo, courseNo, score));
                }
            }
        }
        return result;
    }

    /**
     * 根据课程号查询成绩列表
     * 使用预编译语句执行SELECT操作，查询指定课程的所有成绩记录
     *
     * @param cno 课程号，用于定位要查询的课程成绩记录
     * @return 该课程的成绩列表，未找到返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryByCno(String cno) throws SQLException {
        List<Grade> result = new ArrayList<>();
        String sql = "select * from grade where c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String studentNo = rs.getString("s_no");
                    int score = rs.getInt("score");
                    result.add(new Grade(studentNo, courseNo, score));
                }
            }
        }
        return result;
    }

    /**
     * 根据学号和课程号查询成绩
     * 使用预编译语句执行SELECT操作，根据学号和课程号查询成绩记录
     *
     * @param sno 学号，用于定位要查询的成绩记录
     * @param cno 课程号，用于定位要查询的成绩记录
     * @return 成绩对象，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public Grade queryBySnoAndCno(String sno, String cno) throws SQLException {
        String sql = "select * from grade where s_no=? and c_no=?";
        Grade result = null;
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            preparedStatement.setString(2, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String studentNo = rs.getString("s_no");
                    String courseNo = rs.getString("c_no");
                    int score = rs.getInt("score");
                    result = new Grade(studentNo, courseNo, score);
                }
            }
        }
        return result;
    }


}
