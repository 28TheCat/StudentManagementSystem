package com.wyt.dao;

import com.wyt.domain.Student;
import com.wyt.util.DbcpUtil;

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
     * 查询学生信息的SQL头部
     */
    private static final String SELECTION_Header = "SELECT s_name, s_no, s_sex, s_password FROM student s";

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
        connection = DbcpUtil.getConnection();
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
     * 判断学生是否存在
     *
     * @param sno 学号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String sno) throws SQLException {
        String sql = "SELECT COUNT(*) FROM student WHERE s_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    /**
     * 验证学生登录信息
     *
     * @param sno      学号
     * @param password 密码
     * @return 验证通过返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean validate(String sno, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM student WHERE s_no=? AND s_password=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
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
     * 添加学生到数据库
     * 使用预编译语句执行INSERT操作，防止SQL注入
     *
     * @param student 学生对象，包含学号、姓名、年龄信息
     * @return 受影响的行数，成功返回1，失败返回0
     * @throws SQLException 数据库操作异常
     */
    public int add(Student student) throws SQLException {
        String sql = "INSERT INTO student(s_no, s_name, s_sex, s_password) VALUES(?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, student.getSno());
            preparedStatement.setString(2, student.getName());
            preparedStatement.setString(3, student.getSsex() != null ? student.getSsex() : "");
            preparedStatement.setString(4, student.getSpassword() != null ? student.getSpassword() : "000000");
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 更新学生信息（姓名和性别）
     *
     * @param sno   学号
     * @param sname 学生姓名
     * @param ssex  学生性别
     * @return 受影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int updateInfo(String sno, String sname, String ssex) throws SQLException {
        String sql = "UPDATE student SET s_name=?, s_sex=? WHERE s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sname);
            preparedStatement.setString(2, ssex);
            preparedStatement.setString(3, sno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 根据学号查询学生密码
     *
     * @param sno 学号
     * @return 密码，未找到返回null
     * @throws SQLException 数据库操作异常
     */
    public String queryPassword(String sno) throws SQLException {
        String sql = "select s_password from student where s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("s_password");
                } else {
                    return null;
                }
            }
        }
    }

    /**
     * 更新学生密码
     *
     * @param sno        学号
     * @param newPassword 新密码
     * @return 受影响的行数
     * @throws SQLException 数据库操作异常
     */
    public int updatePassword(String sno, String newPassword) throws SQLException {
        String sql = "UPDATE student SET s_password=? WHERE s_no=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, newPassword);
            preparedStatement.setString(2, sno);
            return preparedStatement.executeUpdate();
        }
    }

    /**
     * 查询所有已选课的学生列表
     * 查询在grade表中有记录的所有学生信息
     *
     * @return 已选课学生列表，未选课返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> queryAllSelected() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s_name, s_no, s_sex, s_password FROM student WHERE s_no IN (SELECT DISTINCT s_no FROM grade)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    String studentName = rs.getString("s_name");
                    String studentNo = rs.getString("s_no");
                    String studentSex = rs.getString("s_sex");
                    String studentPassword = rs.getString("s_password");
                    list.add(new Student(studentName, studentNo, studentSex, studentPassword));
                }
            }
        }
        return list;
    }

    /**
     * 查询已选课学生信息（按学号）
     * 查询指定学号的学生，如果该学生已选课则返回学生列表
     *
     * @param sno 学号
     * @return 学生列表，未选课返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> querySelectedBySno(String sno) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT DISTINCT s.* FROM student s " +
                "INNER JOIN grade g ON s.s_no = g.s_no " +
                "WHERE s.s_no = ?";

        // try-with-resources自动关闭PreparedStatement
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            // ResultSet同样自动关闭
            try (ResultSet rs = preparedStatement.executeQuery()) {
                // 循环读取所有匹配行（学号唯一，最多1条）
                while (rs.next()) {
                    String studentName = rs.getString("s_name");
                    String studentNo = rs.getString("s_no");
                    String studentSex = rs.getString("s_sex");
                    String studentPassword = rs.getString("s_password");
                    // 封装学生对象存入集合
                    list.add(new Student(studentName, studentNo, studentSex, studentPassword));
                }
            }
        }
        // 不额外捕获SQLException，向上抛出给业务层处理
        return list;
    }

    /**
     * 查询所有学生信息
     * 查询学生表中的所有记录
     *
     * @return 学生列表，无学生返回空列表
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
                    String studentSex = rs.getString("s_sex");
                    String studentPassword = rs.getString("s_password");
                    result.add(new Student(studentName, studentNo, studentSex, studentPassword));
                }
            }
        }
        return result;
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
                    String sex = rs.getString("s_sex");
                    String password = rs.getString("s_password");
                    return new Student(name, snoValue, sex, password);
                }
            }
        }
        return null;
    }

    /**
     * 查询选了指定教师指定课程的学生信息
     * 根据学号、教师工号和课程号查询学生是否选修了该教师开设的该课程
     *
     * @param sno 学号
     * @param tno 教师工号
     * @param cno 课程号
     * @return 学生对象，未找到或未选课返回null
     * @throws SQLException 数据库操作异常
     */
    public Student querySelectedBySnoTnoCno(String sno, String tno, String cno) throws SQLException {
        if (sno == null || sno.isBlank() || tno == null || tno.isBlank() || cno == null || cno.isBlank()) {
            return null;
        }

        String sql = SELECTION_Header + " WHERE s_no=? AND s_no IN "
                + "(select distinct s_no from grade where open_id=(select open_id from open where t_no=? and c_no=?))";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, sno);
            statement.setString(2, tno);
            statement.setString(3, cno);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Student(
                            resultSet.getString("s_name"),
                            resultSet.getString("s_no"),
                            resultSet.getString("s_sex"),
                            resultSet.getString("s_password")
                    );
                }
                return null;
            }
        }
    }

    /**
     * 查询选了指定课程的学生信息
     * 根据课程号和学号查询学生是否选修了该课程
     *
     * @param cno 课程号
     * @param sno 学号
     * @return 学生对象，未找到或未选课返回null
     * @throws SQLException 数据库操作异常
     */
    public Student querySelectedCourseBySno(String cno, String sno) throws SQLException {
        if (cno == null || cno.isBlank() || sno == null || sno.isBlank()) {
            return null;
        }
        String sql = SELECTION_Header + " WHERE s_no=? AND s_no IN "
                + "(select distinct s_no from grade where open_id in (select open_id from open where c_no=?))";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, sno);
            statement.setString(2, cno);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Student(
                            resultSet.getString("s_name"),
                            resultSet.getString("s_no"),
                            resultSet.getString("s_sex"),
                            resultSet.getString("s_password")
                    );
                }
                return null;
            }
        }
    }

    /**
     * 查询所有选修了指定课程的学生列表
     * 根据课程号查询所有选修该课程的学生信息
     *
     * @param cno 课程号
     * @return 学生列表，无学生选修返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> queryAllSelectedCourse(String cno) throws SQLException {
        List<Student> list = new ArrayList<>();
        if (cno == null || cno.isBlank()) {
            return list;
        }
        String sql = SELECTION_Header + " WHERE s_no in "
                + "(select distinct s_no from grade where open_id in (select open_id from open where c_no=?))";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, cno);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    list.add(new Student(
                            resultSet.getString("s_name"),
                            resultSet.getString("s_no"),
                            resultSet.getString("s_sex"),
                            resultSet.getString("s_password")
                    ));
                }
            }
        }
        return list;
    }

    /**
     * 根据学号删除学生
     * 使用预编译语句执行DELETE操作，根据学号删除对应的学生记录
     *
     * @param sno 学号，用于定位要删除的学生记录
     * @return 受影响的行数，成功删除返回1，未找到返回0
     * @throws SQLException 数据库操作异常
     */
    public int delete(String sno) throws SQLException {
        String sql = "DELETE FROM student WHERE s_no = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, sno);
            return preparedStatement.executeUpdate();
        }
    }


}
