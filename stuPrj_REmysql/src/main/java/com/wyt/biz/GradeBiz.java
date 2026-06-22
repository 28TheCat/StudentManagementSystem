package com.wyt.biz;

import com.wyt.dao.CourseDao;
import com.wyt.dao.GradeDao;
import com.wyt.dao.StudentDao;
import com.wyt.domain.Grade;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.List;

/**
 * 成绩业务逻辑类
 * 负责成绩信息的业务逻辑处理，包括选课、退选、成绩录入、查询等操作
 */
public class GradeBiz {
    /** 成绩数据访问对象 */
    private GradeDao gradeDao;
    /** 学生数据访问对象 */
    private StudentDao studentDao;
    /** 课程数据访问对象 */
    private CourseDao courseDao;
    /** 单例实例 */
    private static GradeBiz instance = null;

    /**
     * 私有构造方法
     * @throws SQLException 数据库连接异常
     */
    private GradeBiz() throws SQLException {
        gradeDao = GradeDao.getInstance();
        studentDao = StudentDao.getInstance();
        courseDao = CourseDao.getInstance();
    }

    /**
     * 获取单例实例（线程安全）
     * @return GradeBiz 实例
     * @throws SQLException 数据库连接异常
     */
    public static synchronized GradeBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new GradeBiz();
        }
        return instance;
    }

    /**
     * 判断指定学生指定课程的成绩是否存在
     * @param sno 学号
     * @param cno 课程号
     * @return 存在返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String sno, String cno) throws SQLException {
        return gradeDao.exist(sno, cno);
    }

    /**
     * 添加成绩（选课）
     * @param grade 成绩对象
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（学生不存在、课程不存在、已选课）
     * @throws SQLException 数据库操作异常
     */
    public int add(Grade grade) throws OperationFailureException, SQLException {
        if (!studentDao.exist(grade.getSno())) {
            throw new OperationFailureException("学生不存在");
        }
        if (!courseDao.exist(grade.getCno())) {
            throw new OperationFailureException("课程不存在");
        }
        if (exist(grade.getSno(), grade.getCno())) {
            throw new OperationFailureException("该学生已选此课程");
        }
        return gradeDao.add(grade);
    }

    /**
     * 删除成绩（退选）
     * @param sno 学号
     * @param cno 课程号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（成绩记录不存在）
     * @throws SQLException 数据库操作异常
     */
    public int delete(String sno, String cno) throws OperationFailureException, SQLException {
        if (!exist(sno, cno)) {
            throw new OperationFailureException("成绩记录不存在");
        }
        return gradeDao.delete(sno, cno);
    }

    /**
     * 更新成绩（录入/修改成绩）
     * @param sno 学号
     * @param cno 课程号
     * @param score 新成绩
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（成绩记录不存在、成绩超出范围）
     * @throws SQLException 数据库操作异常
     */
    public int update(String sno, String cno, int score) throws OperationFailureException, SQLException {
        if (!exist(sno, cno)) {
            throw new OperationFailureException("成绩记录不存在");
        }
        if (score < 0 || score > 100) {
            throw new OperationFailureException("成绩必须在0-100之间");
        }
        return gradeDao.update(sno, cno, score);
    }

    /**
     * 根据学号和课程号查询成绩
     * @param sno 学号
     * @param cno 课程号
     * @return 成绩对象，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public Grade queryBySnoAndCno(String sno, String cno) throws SQLException {
        return gradeDao.queryBySnoAndCno(sno, cno);
    }

    /**
     * 根据学号查询该学生所有成绩
     * @param sno 学号
     * @return 成绩列表
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryBySno(String sno) throws OperationFailureException, SQLException {
        if (!studentDao.exist(sno)) {
            throw new OperationFailureException("学生不存在");
        }
        return gradeDao.queryBySno(sno);
    }

    /**
     * 根据课程号查询该课程所有成绩
     * @param cno 课程号
     * @return 成绩列表
     * @throws OperationFailureException 业务异常（课程不存在）
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryByCno(String cno) throws OperationFailureException, SQLException {
        if (!courseDao.exist(cno)) {
            throw new OperationFailureException("课程不存在");
        }
        return gradeDao.queryByCno(cno);
    }

    /**
     * 查询所有成绩信息
     * @return 成绩列表
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAll() throws SQLException {
        return gradeDao.queryAll();
    }

    /**
     * 根据学号查询该学生所有成绩
     * @param currentSno 学号
     * @return 成绩列表
     * @throws OperationFailureException 业务异常（学生不存在）
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAllGradesBySno(String currentSno) throws OperationFailureException, SQLException {
        return queryBySno(currentSno);
    }

    /**
     * 根据学号、教师工号、课程号查询成绩
     * @param currentSno 学号
     * @param tno 教师工号
     * @param cno 课程号
     * @return 成绩对象，不存在返回null
     * @throws SQLException 数据库操作异常
     */
    public Grade queryGradeBySnoTnoCno(String currentSno, String tno, String cno) throws SQLException {
        return gradeDao.queryBySnoAndCno(currentSno, cno);
    }

    /**
     * 录入成绩
     * @param sno 学号
     * @param currentTno 当前教师工号
     * @param cno 课程号
     * @param score 成绩
     * @return 影响的行数
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int inputScore(String sno, String currentTno, String cno, int score) throws OperationFailureException, SQLException {
        return update(sno, cno, score);
    }

    /**
     * 退选课程
     * @param currentSno 学号
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int unselectCourse(String currentSno, String tno, String cno) throws OperationFailureException, SQLException {
        return delete(currentSno, cno);
    }

    /**
     * 选课
     * @param currentSno 学号
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int selectCourse(String currentSno, String tno, String cno) throws OperationFailureException, SQLException {
        Grade grade = new Grade(currentSno, cno, 0);
        return add(grade);
    }

    /**
     * 根据课程号查询该课程所有成绩
     * @param cno 课程号
     * @return 成绩列表
     * @throws OperationFailureException 业务异常（课程不存在）
     * @throws SQLException 数据库操作异常
     */
    public List<Grade> queryAllGradesByCno(String cno) throws OperationFailureException, SQLException {
        return queryByCno(cno);
    }
}
