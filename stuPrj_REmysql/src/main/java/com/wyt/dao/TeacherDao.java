package com.wyt.dao;

import com.wyt.domain.Course;
import com.wyt.domain.Teacher;
import com.wyt.util.DbcpUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 教师数据访问对象
 * 负责教师信息的数据库增删改查操作
 */
public class TeacherDao {
    /**
     * 单例实例
     */
    private static TeacherDao instance = null;
    /**
     * 数据库连接
     */
    private Connection connection = null;
    /**
     * 课程数据访问对象
     */
    private CourseDao courseDao = null;

    /**
     * 私有构造方法
     *
     * @throws SQLException 数据库连接异常
     */
    private TeacherDao() throws SQLException {
        connection = DbcpUtil.getConnection();
        courseDao = CourseDao.getInstance();
    }

    /**
     * 获取单例实例
     *
     * @return TeacherDao 实例
     * @throws SQLException 数据库连接异常
     */
    public static TeacherDao getInstance() throws SQLException {
        if (instance == null) {
            instance = new TeacherDao();
        }
        return instance;
    }

    /**
     * 判断教师是否存在
     *
     * @param tno 教师工号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String tno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM teacher WHERE t_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /**
     * 添加教师信息
     *
     * @param teacher 教师对象
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int add(Teacher teacher) throws SQLException {
        String sql = "INSERT INTO teacher(t_no, t_name, t_age, t_password) VALUES(?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, teacher.getTno());
            preparedStatement.setString(2, teacher.getTname());
            preparedStatement.setInt(3, teacher.getTage());
            preparedStatement.setString(4, teacher.getTpassword());
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 验证教师登录信息
     *
     * @param tno      教师工号
     * @param password 密码
     * @return 验证通过返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean validate(String tno, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM teacher WHERE t_no=? AND t_password=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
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
     * 查询所有开课信息
     *
     * @return 开课课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAllOpen() throws SQLException {
        return courseDao.queryAllOpen();
    }

    /**
     * 根据教师工号查询所开课程
     *
     * @param tno 教师工号
     * @return 教师所开课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryOpenByTno(String tno) throws SQLException {
        String sql = "SELECT c.c_no FROM open o WHERE o.t_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                List<Course> result = new ArrayList<>();
                while (rs.next()) {
                    String cno = rs.getString("c_no");
                    Course course = courseDao.queryByCno(cno);
                    if (course != null) {
                        result.add(course);
                    }
                }
                return result;
            }
        }
    }

    /**
     * 判断教师是否存在（通过查询教师表）
     *
     * @param tno 教师工号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean isOpen(String tno) throws SQLException {
        String sql = "SELECT * FROM teacher WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * 根据教师工号查询密码
     *
     * @param tno 教师工号
     * @return 密码字符串，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public String queryPassword(String tno) throws SQLException {
        String sql = "SELECT t_password FROM teacher WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("t_password");
                }
            }
        }
        return null;
    }

    /**
     * 删除教师信息
     *
     * @param tno 教师工号
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int delete(String tno) throws SQLException {
        String sql = "DELETE FROM teacher WHERE t_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 更新教师信息（姓名和年龄）
     *
     * @param tno   教师工号
     * @param tname 教师姓名
     * @param tage  教师年龄
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int updateInfo(String tno, Teacher teacher) throws SQLException {
        String sql = "UPDATE teacher SET t_name=?, t_age=? WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, teacher.getTname());
            preparedStatement.setInt(2, teacher.getTage());
            preparedStatement.setString(3, tno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 更新教师密码
     *
     * @param tno         教师工号
     * @param newPassword 新密码
     * @return 影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int updatePassword(String tno, String newPassword) throws SQLException {
        String sql = "UPDATE teacher SET t_password=? WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, newPassword);
            preparedStatement.setString(2, tno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据教师工号查询教师信息
     *
     * @param tno 教师工号
     * @return 教师对象，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public Teacher queryByTno(String tno) throws SQLException {
        String sql = "SELECT * FROM teacher WHERE t_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, tno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("t_name");
                    int age = rs.getInt("t_age");
                    String password = rs.getString("t_password");
                    return new Teacher(tno, name, age, password);
                }
            }
        }
        return null;
    }

    /**
     * 查询所有教师信息
     *
     * @return 教师列表
     * @throws SQLException 数据库操作异常
     */
    public List<Teacher> queryAll() throws SQLException {
        List<Teacher> result = new ArrayList<>();
        String sql = "SELECT * FROM teacher";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String tno = rs.getString("t_no");
                    String tname = rs.getString("t_name");
                    int tage = rs.getInt("t_age");
                    String tpassword = rs.getString("t_password");
                    result.add(new Teacher(tno, tname, tage, tpassword));
                }
            }
        }
        return result;
    }

    public Teacher queryOpenTeacher(String tno) throws SQLException {
        return queryByTno(tno);
    }
}
