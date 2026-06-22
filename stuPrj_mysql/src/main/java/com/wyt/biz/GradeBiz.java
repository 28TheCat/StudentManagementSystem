package com.wyt.biz;

import com.wyt.dao.CourseDao;
import com.wyt.dao.GradeDao;
import com.wyt.dao.StudentDao;
import com.wyt.domain.Grade;
import com.wyt.exception.MyException;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 成绩业务逻辑类
 * 负责成绩相关的业务处理，包括数据验证、业务规则检查和事务管理
 */
public class GradeBiz {
    /** 成绩数据访问对象 */
    private GradeDao gradeDao;

    /** 学生数据访问对象（用于关联验证） */
    private StudentDao studentDao;

    /** 课程数据访问对象（用于关联验证） */
    private CourseDao courseDao;

    /** 单例实例 */
    private static GradeBiz instance = null;

    /**
     * 私有构造方法，初始化数据访问对象
     * @throws SQLException 数据库操作异常
     */
    public GradeBiz() throws SQLException {
        gradeDao = GradeDao.getInstance();
        studentDao = StudentDao.getInstance();
        courseDao = CourseDao.getInstance();
    }

    /**
     * 获取GradeBiz的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     * @return GradeBiz的单例实例
     * @throws SQLException 数据库操作异常
     */
    public static synchronized GradeBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new GradeBiz();
        }
        return instance;
    }

    /**
     * 添加成绩
     * 验证规则：确保该学生的该课程成绩不存在重复记录
     * @param grade 成绩对象
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如成绩已存在）
     */
    public int add(Grade grade) throws MyException, SQLException {
        if (gradeDao.queryBySnoAndCno(grade.getSno(), grade.getCno()) == null) {
            return gradeDao.add(grade);
        }
        throw new MyException("该成绩已存在");
    }

    /**
     * 根据学号删除所有成绩记录（级联删除）
     * 验证规则：确保学生存在
     * @param sno 学号
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如学生不存在）
     */
    public int deleteAll(String sno) throws MyException, SQLException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("无法查询到此学生");
        }
        return gradeDao.deleteAll(sno);
    }

    /**
     * 根据课程号删除成绩记录（级联删除）
     * 验证规则：确保课程存在
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如课程不存在）
     */
    public int deleteByCno(String cno) throws MyException, SQLException {
        if (courseDao.queryByCno(cno) == null) {
            throw new MyException("不存在这个课程");
        }
        return gradeDao.deleteByCno(cno);
    }

    /**
     * 根据学号查询成绩列表
     * 验证规则：确保学生存在
     * @param sno 学号
     * @return 成绩列表
     * @throws MyException 业务异常（如学生不存在）
     */
    public List<Grade> queryBySno(String sno) throws MyException, SQLException {
        if (studentDao.queryBySno(sno) == null) {
            throw new MyException("无法查询到此学生");
        }
        return gradeDao.queryBySno(sno);
    }

    /**
     * 根据课程号查询成绩列表
     * 验证规则：确保课程存在
     * @param cno 课程号
     * @return 成绩列表
     * @throws MyException 业务异常（如课程不存在）
     */
    public List<Grade> queryByCno(String cno) throws MyException, SQLException {
        if (courseDao.queryByCno(cno) == null) {
            throw new MyException("不存在这个课程");
        }
        return gradeDao.queryByCno(cno);
    }

    /**
     * 查询所有成绩记录
     * @return 成绩列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAll() throws SQLException {
        return gradeDao.queryAll();
    }

    /**
     * 更新成绩信息
     * 验证规则：确保成绩记录存在
     * @param sno 学号
     * @param cno 课程号
     * @param score 新成绩
     * @return 成功返回1，失败返回0
     * @throws MyException 业务异常（如成绩记录不存在）
     */
    public int update(String sno, String cno, int score) throws MyException, SQLException {
        if (gradeDao.queryBySnoAndCno(sno, cno) == null) {
            throw new MyException("成绩记录不存在");
        }
        return gradeDao.update(new Grade(sno, cno, score));
    }

    /**
     * 根据学号和课程号删除成绩记录
     * 验证规则：确保成绩记录存在
     * @param sno 学号
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     */
    public int delete(String sno, String cno) throws SQLException {
        Grade grade = gradeDao.queryBySnoAndCno(sno, cno);
        if (grade == null) {
            return 0;
        }
        return gradeDao.deleteBySnoAndCno(sno, cno);
    }

    /**
     * 根据学号和课程号查询成绩
     * @param sno 学号
     * @param cno 课程号
     * @return 成绩对象，不存在返回null
     */
    public Grade queryBySnoAndCno(String sno, String cno) throws SQLException {
        return gradeDao.queryBySnoAndCno(sno, cno);
    }
}
