package com.wyt.dao;

import com.wyt.domain.Course;
import com.wyt.util.DbcpUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 课程数据访问对象
 * 负责课程数据的持久化操作
 */
public class CourseDao {
    /**
     * 单例实例，保证整个应用中只有一个CourseDao对象
     */
    private static CourseDao courseDao = null;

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
    public CourseDao() throws SQLException {
        connection = DbcpUtil.getConnection();
    }

    /**
     * 获取CourseDao的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     * 使用synchronized保证线程安全
     *
     * @return CourseDao的单例实例
     * @throws SQLException 创建实例时的数据库连接异常
     */
    public static synchronized CourseDao getInstance() throws SQLException {
        if (courseDao == null) {
            courseDao = new CourseDao();
        }
        return courseDao;
    }

    /**
     * 添加课程到数据库
     * 使用预编译语句执行INSERT操作，防止SQL注入
     *
     * @param course 课程对象，包含课程号、课程名称、学分信息
     * @return 受影响的行数，成功返回1，失败返回0
     * @throws SQLException 数据库操作异常
     */
    public int add(Course course) throws SQLException {
        String sql = "insert into course(c_no,c_name,c_credit) values(?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, course.getCno());
            preparedStatement.setString(2, course.getCname());
            preparedStatement.setInt(3, course.getCcredit());
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据课程号删除课程
     * 使用预编译语句执行DELETE操作，根据课程号删除对应的课程记录
     *
     * @param cno 课程号，用于定位要删除的课程记录
     * @return 受影响的行数，成功删除返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int delete(String cno) throws SQLException {
        String sql = "delete from course where c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 判断课程是否存在
     *
     * @param cno 课程号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String cno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM course WHERE c_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }


    /**
     * 更新课程信息
     * 使用预编译语句执行UPDATE操作，根据课程号更新课程的名称和学分
     *
     * @param cno     课程号，用于定位要更新的课程记录
     * @param cname   课程名称，新的课程名称值
     * @param ccredit 课程学分，新的学分值
     * @return 受影响的行数，成功更新返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int update(String cno, String cname, int ccredit) throws SQLException {
        String sql = "update course set c_name=?, c_credit=? where c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cname);
            preparedStatement.setInt(2, ccredit);
            preparedStatement.setString(3, cno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据课程号查询课程
     * 使用预编译语句执行SELECT操作，根据课程号查询课程记录
     *
     * @param cno 课程号，用于定位要查询的课程记录
     * @return 课程对象，未找到返回null
     * @throws SQLException 数据库操作异常
     */
    public Course queryByCno(String cno) throws SQLException {
        String sql = "select * from course where c_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String courseName = rs.getString("c_name");
                    int courseCredit = rs.getInt("c_credit");
                    return new Course(courseNo, courseName, courseCredit);
                }
            }
        }
        return null;
    }


    /**
     * 查询所有课程
     * 使用预编译语句执行SELECT操作，查询所有课程记录
     *
     * @return 所有课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAll() throws SQLException {
        List<Course> result = new ArrayList<>();
        String sql = "select * from course";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String courseName = rs.getString("c_name");
                    int courseCredit = rs.getInt("c_credit");
                    result.add(new Course(courseNo, courseName, courseCredit));
                }
            }
        }
        return result;
    }

    /**
     * 查询所有已开设的课程
     * 从open表中获取所有课程号，然后查询对应的课程信息
     *
     * @return 已开课的课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAllOpen() throws SQLException {
        List<Course> result = new ArrayList<>();
        String sql = "select * from open";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    Course course = queryByCno(courseNo);
                    if (course != null) {
                        result.add(course);
                    }
                }
            }
        }
        return result;
    }

    /**
     * 根据课程名称查询课程列表
     * 使用预编译语句执行SELECT操作，根据课程名称查询匹配的成绩记录
     *
     * @param cname 课程名称，用于查询匹配的成绩记录
     * @return 课程列表，未找到返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryByName(String cname) throws SQLException {
        List<Course> result = new ArrayList<>();
        String sql = "select * from course where c_name=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cname);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String courseNo = rs.getString("c_no");
                    String courseName = rs.getString("c_name");
                    int courseCredit = rs.getInt("c_credit");
                    result.add(new Course(courseNo, courseName, courseCredit));
                }
            }
        }
        return result;
    }
}
