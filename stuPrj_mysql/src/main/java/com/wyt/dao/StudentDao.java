package com.wyt.dao;

import com.wyt.domain.Student;
import com.wyt.util.ConnectionUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 学生数据访问对象
 * 负责学生数据的持久化操作
 */
public class StudentDao {
    /**
     * 单例实例，保证整个应用中只有一个StudentDao对象
     */
    private static StudentDao instance = null;

    /**
     * 数据库连接对象，用于执行SQL操作
     */
    private Connection connection = null;

    /**
     * 私有构造方法，初始化数据库连接
     * 通过ConnectionUtil获取数据库连接
     *
     * @throws SQLException 数据库连接异常
     */
    public StudentDao() throws SQLException {
        // 通过连接工具类获取数据库连接
        connection = ConnectionUtil.getConnection();
    }

    /**
     * 获取StudentDao的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     *
     * @return StudentDao的单例实例
     * @throws SQLException 创建实例时的数据库连接异常
     */
    public static StudentDao getInstance() throws SQLException {
        // 如果实例为空，则创建新实例
        if (instance == null) {
            instance = new StudentDao();
        }
        // 返回单例实例
        return instance;
    }


    /**
     * 添加学生到数据库
     * 使用预编译语句执行INSERT操作，防止SQL注入
     *
     * @param student 学生对象，包含学号、姓名、年龄信息
     * @return 受影响的行数，成功返回1，失败返回0
     * @throws IOException  文件操作异常（保留兼容）
     * @throws SQLException 数据库操作异常
     */
    public int add(Student student) throws SQLException {
        // 定义INSERT SQL语句，使用占位符?防止SQL注入
        String sql = "INSERT INTO student(s_no, s_name, s_age) VALUES(?, ?, ?)";
        // 创建预编译语句对象
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // 设置第一个占位符：学号
        preparedStatement.setString(1, student.getSno());
        // 设置第二个占位符：姓名
        preparedStatement.setString(2, student.getName());
        // 设置第三个占位符：年龄（转为字符串）
        preparedStatement.setString(3, String.valueOf(student.getSage()));
        // 执行更新操作，返回受影响行数
        return preparedStatement.executeUpdate();
    }

    /**
     * 根据学号删除学生
     * 使用预编译语句执行DELETE操作，根据学号删除对应的学生记录
     *
     * @param sno 学号，用于定位要删除的学生记录
     * @return 受影响的行数，成功删除返回1，未找到返回0
     * @throws IOException  文件操作异常（保留兼容）
     * @throws SQLException 数据库操作异常
     */
    public int delete(String sno) throws IOException, SQLException {
        String sql = "DELETE FROM student WHERE s_no = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, sno);
        return preparedStatement.executeUpdate();
    }

    /**
     * 更新学生信息
     * 使用预编译语句执行UPDATE操作，根据学号更新学生的年龄和姓名
     *
     * @param sno  学号，用于定位要更新的学生记录
     * @param sage 学生年龄，新的年龄值
     * @param name 学生姓名，新的姓名值
     * @return 受影响的行数，成功更新返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int update(String sno, int sage, String name) throws SQLException {
        String sql = "update student set s_age=?,s_name=? where s_no=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, String.valueOf(sage));
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, sno);
        return preparedStatement.executeUpdate();
    }

    /**
     * 根据学号查询学生
     * 使用预编译语句执行SELECT操作，根据学号查询学生记录
     *
     * @param sno 学号，用于定位要查询的学生记录
     * @return 学生对象，未找到返回null
     * @throws SQLException 数据库操作异常
     */
    public Student queryBySno(String sno) throws SQLException {
        String sql = "select * from student where s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("s_name");
                    String snoValue = rs.getString("s_no");
                    int age = rs.getInt("s_age");
                    return new Student(name, snoValue, age);
                }
            }
        }
        return null;
    }

    /**
     * 根据姓名查询学生列表
     * 使用预编译语句执行SELECT操作，根据姓名查询匹配的学生记录
     *
     * @param name 学生姓名，用于查询匹配的学生记录
     * @return 学生列表，未找到返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> queryByName(String name) throws SQLException {
        List<Student> result = new ArrayList<>();
        String sql = "select * from student where s_name=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, name);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String studentName = rs.getString("s_name");
                    String studentNo = rs.getString("s_no");
                    int studentAge = rs.getInt("s_age");
                    result.add(new Student(studentName, studentNo, studentAge));
                }
            }
        }
        return result;
    }

    /**
     * 查询所有学生
     * 使用预编译语句执行SELECT操作，查询所有学生记录
     *
     * @return 所有学生列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> queryAll() throws SQLException {
        List<Student> result = new ArrayList<>();
        String sql = "select * from student";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String studentName = rs.getString("s_name");
                    String studentNo = rs.getString("s_no");
                    int studentAge = rs.getInt("s_age");
                    result.add(new Student(studentName, studentNo, studentAge));
                }
            }
        }
        return result;
    }


}
