package com.wyt.biz;

import com.wyt.dao.CourseDao;
import com.wyt.dao.OpenDao;
import com.wyt.dao.TeacherDao;
import com.wyt.domain.Course;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.List;

/**
 * 开课业务逻辑类
 * 负责教师开课信息的业务逻辑处理，包括开课、注销课程等操作
 */
public class OpenBiz {
    /** 开课数据访问对象 */
    private OpenDao openDao;
    /** 教师数据访问对象 */
    private TeacherDao teacherDao;
    /** 课程数据访问对象 */
    private CourseDao courseDao;
    /** 单例实例 */
    private static OpenBiz instance = null;

    /**
     * 私有构造方法
     * @throws SQLException 数据库连接异常
     */
    private OpenBiz() throws SQLException {
        openDao = OpenDao.getInstance();
        teacherDao = TeacherDao.getInstance();
        courseDao = CourseDao.getInstance();
    }

    /**
     * 获取单例实例（线程安全）
     * @return OpenBiz 实例
     * @throws SQLException 数据库连接异常
     */
    public static synchronized OpenBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new OpenBiz();
        }
        return instance;
    }
    
    /**
     * 教师开课
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师不存在、课程不存在、已开课）
     * @throws SQLException 数据库操作异常
     */
    public int open(String tno, String cno) throws OperationFailureException, SQLException {
        if (teacherDao.queryByTno(tno) == null) {
            throw new OperationFailureException("教师不存在");
        }
        if (courseDao.queryByCno(cno) == null) {
            throw new OperationFailureException("课程不存在");
        }
        if (openDao.exist(tno, cno)) {
            throw new OperationFailureException("该教师已开设此课程");
        }
        return openDao.add(tno, cno);
    }

    /**
     * 教师注销课程
     * @param tno 教师工号
     * @param cno 课程号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（未开设此课程）
     * @throws SQLException 数据库操作异常
     */
    public int unopen(String tno, String cno) throws OperationFailureException, SQLException {
        if (!openDao.exist(tno, cno)) {
            throw new OperationFailureException("该教师未开设此课程");
        }
        return openDao.delete(tno, cno);
    }

    /**
     * 判断指定教师是否已开设指定课程
     * @param tno 教师工号
     * @param cno 课程号
     * @return 已开课返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean exist(String tno, String cno) throws SQLException {
        return openDao.exist(tno, cno);
    }

    /**
     * 获取指定教师的开课数量
     * @param tno 教师工号
     * @return 开课数量
     * @throws SQLException 数据库操作异常
     */
    public int getOpenedCountByTno(String tno) throws SQLException {
        return openDao.getOpenedCountByTno(tno);
    }

    /**
     * 获取指定课程的开课教师数量
     * @param cno 课程号
     * @return 开课教师数量
     * @throws SQLException 数据库操作异常
     */
    public int getOpenedCountByCno(String cno) throws SQLException {
        return openDao.getOpenedCountByCno(cno);
    }
}
