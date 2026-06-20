package com.wyt.dao;

import com.wyt.domain.Course;
import com.wyt.util.ConnectionUtil;
import com.wyt.util.PropertiesUtil;
import com.wyt.util.SerializeUtil;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
    
     * @throws SQLException           数据库连接异常
     */
    public CourseDao() throws SQLException {
        connection = ConnectionUtil.getConnection();
    }

    /**
     * 获取CourseDao的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     *
     * @return CourseDao的单例实例
     * @throws SQLException           创建实例时的数据库连接异常
     */
    public static CourseDao getInstance() throws SQLException{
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
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, course.getCno());
        preparedStatement.setString(2, course.getCname());
        preparedStatement.setString(3, course.getCcredit());
        return preparedStatement.executeUpdate();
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
        String sql = "delete * from course where c_no=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, cno);
        return preparedStatement.executeUpdate();
    }


    /**
     * 更新课程信息
     * 使用预编译语句执行UPDATE操作，根据课程号更新课程的名称和学分
     *
     * @param cno     课程号，用于定位要更新的课程记录
     * @param cname   课程名称，新的课程名称值
     * @param ccredit 课程学分，新的学分值
     * @return 受影响的行数，成功更新返回1，未找到返回0
     * @throws IOException 文件操作异常（保留兼容）
     */
    public int update(String cno, String cname, int ccredit) throws IOException {
        String sql ="update * from student where c_no=?";

    }

    /**
     * 根据课程号查询课程
     * 使用遍历方式查询课程列表，根据课程号匹配课程记录
     *
     * @param cno 课程号，用于定位要查询的课程记录
     * @return 课程对象，未找到返回null
     */
    public Course queryByCno(String cno) {
        if (cno == null || cno.isEmpty()) {
            return null;
        }

        for (Course course : courses) {
            if (course.getCno().equals(cno)) {
                return course;
            }
        }
        return null;
    }

    /**
     * 根据课程名称查询课程列表
     * 使用遍历方式查询课程列表，支持模糊匹配课程名称
     *
     * @param cname 课程名称，用于模糊查询匹配的课程记录
     * @return 课程列表，未找到返回空列表
     */
    public List<Course> queryByName(String cname) {
        List<Course> result = new ArrayList<>();
        if (cname == null || cname.isEmpty()) {
            return result;
        }

        for (Course course : courses) {
            if (course.getCname().contains(cname)) {
                result.add(course);
            }
        }
        return result;
    }

    /**
     * 查询所有课程
     * 返回课程列表的副本，避免外部修改影响内部数据
     *
     * @return 所有课程列表
     */
    public List<Course> queryAll() {
        return new ArrayList<>(courses);
    }

    /**
     * 获取课程总数
     *
     * @return 课程总数
     */
    public int getCount() {
        return courses.size();
    }

    /**
     * 保存课程数据到文件
     * 使用序列化方式将课程列表写入文件
     *
     * @return 保存成功返回true，失败返回false
     * @throws IOException 文件操作异常
     */
    private boolean save() throws IOException {
        try {
            SerializeUtil.filename = FILENAME;
            SerializeUtil.serialize(courses);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
