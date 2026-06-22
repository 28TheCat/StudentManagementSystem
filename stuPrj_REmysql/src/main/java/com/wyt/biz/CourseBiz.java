package com.wyt.biz;

import com.wyt.dao.CourseDao;
import com.wyt.dao.GradeDao;
import com.wyt.domain.Course;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.List;

/**
 * 课程业务逻辑类
 * 负责课程相关的业务处理，包括数据验证和事务管理
 */
public class CourseBiz {
    /** 课程数据访问对象 */
    private CourseDao courseDao;
    /** 成绩数据访问对象（用于级联操作） */
    private GradeDao gradeDao;
    /** 单例实例 */
    private static CourseBiz instance = null;

    /**
     * 私有构造方法，初始化数据访问对象
     * @throws SQLException 数据库操作异常
     */
    private CourseBiz() throws SQLException {
        courseDao = CourseDao.getInstance();
        gradeDao = GradeDao.getInstance();
    }

    /**
     * 获取CourseBiz的单例实例
     * 采用懒汉式单例模式，第一次调用时才创建实例
     * @return CourseBiz的单例实例
     * @throws SQLException 数据库操作异常
     */
    public static synchronized CourseBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new CourseBiz();
        }
        return instance;
    }

    /**
     * 添加课程
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如课程号已存在）
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String cno) throws SQLException {
        return courseDao.exist(cno);
    }

    /**
     * 添加课程
     * @param course 课程对象
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如课程号已存在）
     * @throws SQLException 数据库操作异常
     */
    public int add(Course course) throws OperationFailureException, SQLException {
        if (exist(course.getCno())) {
            throw new OperationFailureException("该课程号已存在");
        }
        return courseDao.add(course);
    }

    /**
     * 删除课程（级联删除关联成绩）
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如课程不存在）
     * @throws SQLException 数据库操作异常
     */
    public int delete(String cno) throws OperationFailureException, SQLException {
        if (!exist(cno)) {
            throw new OperationFailureException("该课程不存在");
        }
        gradeDao.deleteByCno(cno);
        courseDao.delete(cno);
        return 1;
    }

    /**
     * 根据课程号查询课程
     * @param cno 课程号
     * @return 课程对象
     * @throws OperationFailureException 业务异常（如课程不存在）
     * @throws SQLException 数据库操作异常
     */
    public Course queryByCno(String cno) throws OperationFailureException, SQLException {
        Course course = courseDao.queryByCno(cno);
        if (course == null) {
            throw new OperationFailureException("该课程不存在");
        }
        return course;
    }

    /**
     * 查询所有课程
     * @return 课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAll() throws SQLException {
        return courseDao.queryAll();
    }

    /**
     * 根据课程名称查询课程列表
     * @param cname 课程名称
     * @return 课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryByName(String cname) throws SQLException {
        return courseDao.queryByName(cname);
    }

    /**
     * 更新课程信息
     * @param cno 课程号
     * @param cname 课程名称
     * @param ccredit 课程学分
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常（如课程不存在）
     * @throws SQLException 数据库操作异常
     */
    public int update(String cno, String cname, int ccredit) throws OperationFailureException, SQLException {
        if (!exist(cno)) {
            throw new OperationFailureException("该课程不存在");
        }
        return courseDao.update(cno, cname, ccredit);
    }

    /**
     * 更新课程信息（含课程号变更）
     * @param oldCno 旧课程号
     * @param course 新课程对象
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int updateCourse(String oldCno, Course course) throws OperationFailureException, SQLException {
        if (!exist(oldCno)) {
            throw new OperationFailureException("原课程不存在");
        }
        return courseDao.update(oldCno, course.getCname(), course.getCcredit());
    }

    /**
     * 注册课程
     * @param course 课程对象
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int registerCourse(Course course) throws OperationFailureException, SQLException {
        return add(course);
    }

    /**
     * 注销课程
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     * @throws OperationFailureException 业务异常
     * @throws SQLException 数据库操作异常
     */
    public int unregister(String cno) throws OperationFailureException, SQLException {
        return delete(cno);
    }

    /**
     * 查询所有已开课课程
     * @return 已开课课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAllOpenCourses() throws SQLException {
        return courseDao.queryAllOpen();
    }

    /**
     * 根据课程号查询已开课课程
     * @param cno 课程号
     * @return 课程对象
     * @throws SQLException 数据库操作异常
     */
    public Course queryOpenCourse(String cno) throws SQLException {
        return courseDao.queryByCno(cno);
    }

    /**
     * 查询所有课程
     * @return 课程列表
     * @throws SQLException 数据库操作异常
     */
    public List<Course> queryAllCourses() throws SQLException {
        return courseDao.queryAll();
    }

    /**
     * 根据课程号查询课程
     * @param cno 课程号
     * @return 课程对象
     * @throws SQLException 数据库操作异常
     */
    public Course queryCourse(String cno) throws SQLException {
        return courseDao.queryByCno(cno);
    }
}
