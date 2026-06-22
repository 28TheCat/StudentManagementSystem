package com.wyt.biz;

import com.wyt.dao.GradeDao;
import com.wyt.dao.StudentDao;
import com.wyt.domain.Student;
import com.wyt.exception.MyException;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 学生业务逻辑类
 * 负责学生相关的业务处理，包括数据验证和事务管理
 */
public class StudentBiz {
    /** 学生数据访问对象 */
    private StudentDao studentDao;
    /** 成绩数据访问对象（用于级联操作） */
    private GradeDao gradeDao;
    /** 单例实例 */
    private static StudentBiz instance = null;

    /**
     * 私有构造方法，初始化数据访问对象
     * @throws SQLException 数据库操作异常
     */
    public StudentBiz() throws SQLException {
        studentDao = StudentDao.getInstance();
        gradeDao = GradeDao.getInstance();
    }

    /**
     * 获取StudentBiz的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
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
     * 添加学生
     * @param student 学生对象
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如学号已存在）
     * @throws IOException 文件操作异常
     */
    public int add(@NotNull Student student) throws MyException, IOException, SQLException {
        if (studentDao.queryBySno(student.getSno()) != null) {
            throw new MyException("该生已经在学生列表中");
        }
        return studentDao.add(student);
    }

    /**
     * 删除学生（级联删除关联成绩）
     * @param sno 学号
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如学生不存在）
     * @throws IOException 文件操作异常
     */
    public int delete(String sno) throws IOException, MyException, SQLException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("该生不在学生列表中");
        }
        gradeDao.deleteAll(sno);
        studentDao.delete(sno);
        return 1;
    }

    /**
     * 根据学号查询学生
     * @param sno 学号
     * @return 学生对象
     * @throws MyException 业务异常（如学生不存在）
     */
    public Student queryBySno(String sno) throws MyException, SQLException {
        Student student = studentDao.queryBySno(sno);
        if (student == null) {
            throw new MyException("该生不在学生列表中");
        }
        return student;
    }

    /**
     * 查询所有学生
     * @return 学生列表
     * @throws IOException 文件操作异常
     * @throws MyException 业务异常
     */
    public List<Student> queryAll() throws IOException, MyException, SQLException {
        return studentDao.queryAll();
    }

    /**
     * 更新学生信息
     * @param sno 学号
     * @param sage 年龄
     * @param name 姓名
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如学生不存在）
     * @throws IOException 文件操作异常
     */
    public int update(String sno, int sage, String name) throws MyException, IOException, SQLException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("该生不在学生列表中");
        }
        return studentDao.update(sno, sage, name);
    }
}
