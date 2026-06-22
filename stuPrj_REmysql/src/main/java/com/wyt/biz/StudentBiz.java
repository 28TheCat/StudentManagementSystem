package com.wyt.biz;

import com.wyt.dao.GradeDao;
import com.wyt.dao.StudentDao;
import com.wyt.dao.TeacherDao;
import com.wyt.domain.Student;
import com.wyt.exception.OperationFailureException;
import org.jetbrains.annotations.NotNull;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * 学生业务逻辑类
 * 负责学生相关的业务处理，包括数据验证和事务管理
 */
public class StudentBiz {
    /**
     * 学生数据访问对象
     */
    private StudentDao studentDao;
    /**
     * 成绩数据访问对象（用于级联操作）
     */
    private GradeDao gradeDao;
    /**
     * 成绩数据访问对象（用于级联操作）
     */
    private TeacherDao teacherDao;
    /**
     * 单例实例
     */
    private static StudentBiz instance = null;

    /**
     * 私有构造方法，初始化数据访问对象
     *
     * @throws SQLException 数据库操作异常
     */
    private StudentBiz() throws SQLException {
        studentDao = StudentDao.getInstance();
        gradeDao = GradeDao.getInstance();
        teacherDao=TeacherDao.getInstance();
    }

    /**
     * 获取StudentBiz的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     *
     * @return StudentBiz的单例实例
     * @throws SQLException 数据库操作异常
     */
    public static synchronized StudentBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new StudentBiz();
        }
        return instance;
    }
    /**
     * 学生注册方法
     *
     * @param student 学生对象
     * @return 注册成功返回true
     * @throws SQLException              数据库操作异常
     * @throws OperationFailureException 业务异常（学生信息不完整或学号已存在）
     */
    public boolean register(Student student) throws SQLException, OperationFailureException {
        if (student == null || student.getSno() == null || student.getName() == null) {
            throw new OperationFailureException("注册失败：学生信息不完整");
        }
        if (exist(student.getSno())) {
            throw new OperationFailureException("注册失败：学号已存在");
        }

        studentDao.add(student);
        return true; // 注册成功
    }

    /**
     * 学生登录方法
     *
     * @param sno      学号
     * @param password 密码
     * @return 登录成功返回true
     * @throws SQLException             数据库操作异常
     * @throws IllegalArgumentException 登录失败时抛出
     */
    public boolean login(String sno, String password) throws SQLException {
        if (sno == null || password == null || !studentDao.validate(sno, password)) {
            throw new IllegalArgumentException("登录失败");
        }

        return true; // 登录成功
    }

    /**
     * 显示学生信息
     *
     * @param sno 学号
     * @throws SQLException              数据库操作异常
     * @throws OperationFailureException 业务异常（学生不存在）
     */
    public void display(String sno) throws SQLException, OperationFailureException {
        if (sno == null) {
            throw new IllegalArgumentException("查找失败");
        }
        Student student = queryStudentBySno(sno);
        if (student == null) {
            throw new OperationFailureException("查找失败");
        }
        System.out.println("学号: " + student.getSno());
        System.out.println("姓名: " + student.getName());
        System.out.println("性别: " + student.getSsex());
        System.out.println("密码: " + student.getSpassword());
    }
       /**
     * 修改个人资料
     * 不允许更新学号，不修改密码，仅更新姓名和性别
     *
     * @param sno   学号（用于定位学生，不参与更新）
     * @param sname 新的学生姓名
     * @param ssex  新的学生性别
     * @return 受影响的行数，成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException              数据库操作异常
     */
    public int updateInfo(String sno, String sname, String ssex) throws OperationFailureException, SQLException {
        if (!exist(sno)) {
            throw new OperationFailureException("更新失败：学生不存在");
        }
        return studentDao.updateInfo(sno, sname, ssex);
    }

    /**
     * 更新学生密码
     *
     * @param sno         学号
     * @param newPassword 新密码
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（学生不存在或新旧密码相同）
     * @throws SQLException              数据库操作异常
     */
    public int updatePassword(String sno, String newPassword) throws OperationFailureException, SQLException {
        Student student = studentDao.queryBySno(sno);
        if (student == null) {
            throw new OperationFailureException("不存在该学生");
        }
        if (newPassword.equals(student.getSpassword())) {
            throw new OperationFailureException("新旧密码一样");
        }
        return studentDao.updatePassword(sno, newPassword);
    }
    //查询所有选了课的学生
    public List<Student> queryAllStudentsOfSelectedCourse() throws SQLException {
        return studentDao.queryAllSelected();
    }
    //
    /**
     * 判断学生是否存在
     *
     * @param sno 学号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String sno) throws SQLException {
        return studentDao.exist(sno);
    }






    /**
     * 添加学生
     *
     * @param student 学生对象
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如学号已存在）
     */
    public int add(@NotNull Student student) throws OperationFailureException, SQLException {
        if (exist(student.getSno())) {
            throw new OperationFailureException("该生已经在学生列表中");
        }
        return studentDao.add(student);
    }


    /**
     * 删除学生（级联删除关联成绩）
     *
     * @param sno 学号
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如学生不存在）
     */
    public boolean unregister(String sno) throws OperationFailureException, SQLException {
        if (!exist(sno)) {
            throw new OperationFailureException("该生不在学生列表中");
        }
        gradeDao.deleteAll(sno);
        studentDao.delete(sno);
        return true; // 注销成功
    }

    /**
     * 根据学号查询学生
     *
     * @param sno 学号
     * @return 学生对象
     * @throws OperationFailureException 业务异常（如学生不存在）
     */
    public Student queryStudentBySno(String sno) throws OperationFailureException, SQLException {
        Student student = studentDao.queryBySno(sno);
        if (student == null) {
            throw new OperationFailureException("查找失败");
        }
        return student;
    }

    /**
     * 查询所有学生
     *
     * @return 学生列表
     * @throws OperationFailureException 业务异常
     */
    public List<Student> queryAllStudents() throws OperationFailureException, SQLException {
        List<Student> students = studentDao.queryAll();
        if (students == null || students.isEmpty()) {
            throw new OperationFailureException("学生列表为空");
        }
        return new ArrayList<>(students);
    }





    /**
     * 更新学生个人资料（姓名和性别）
     *
     * @param sno   学号
     * @param sname 学生姓名
     * @param ssex  学生性别
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException              数据库操作异常
     */
    public int updateInfo(String currentSno, Student student) throws SQLException, OperationFailureException {
        return studentDao.updateInfo(currentSno, student.getSnoSname(), student.getSsex());
    }

    /**
     * 根据学号查询学生（简化版）
     *
     * @param sno 学号
     * @return 学生对象
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException              数据库操作异常
     */
    public Student queryBySno(String sno) throws OperationFailureException, SQLException {
        return queryStudentBySno(sno);
    }

    /**
     * 查询所有学生（简化版）
     *
     * @return 学生列表，无学生返回空列表
     * @throws SQLException 数据库操作异常
     */
    public List<Student> queryAll() throws SQLException {
        try {
            return queryAllStudents();
        } catch (OperationFailureException e) {
            return new ArrayList<>();
        }
    }

    /**
     * 删除学生（级联删除）
     *
     * @param sno 学号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException              数据库操作异常
     */
    public int delete(String sno) throws OperationFailureException, SQLException {
        unregister(sno);
        return 1;
    }



    /**
     * 查询选了指定课程的学生信息
     * @param sno 学号
     * @return 学生对象
     * @throws SQLException 数据库操作异常
     */
    public Student queryStudentOfSelectedCourseBySno(String sno) throws SQLException {
        if (!exist(sno)){
            return null;
        }
        return studentDao.queryBySno(sno);
    }
}
