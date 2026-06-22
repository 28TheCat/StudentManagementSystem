package com.wyt.biz;

import com.wyt.dao.GradeDao;
import com.wyt.dao.OpenDao;
import com.wyt.dao.TeacherDao;
import com.wyt.domain.Teacher;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 教师业务逻辑类
 * 负责教师信息的业务逻辑处理，包括注册、登录、增删改查等操作
 */
public class TeacherBiz {
    /**
     * 教师数据访问对象
     */
    private TeacherDao teacherDao;
    /**
     * 开课数据访问对象
     */
    private OpenDao openDao;
    /**
     * 成绩数据访问对象
     */
    private GradeDao gradeDao;
    /**
     * 单例实例
     */
    private static TeacherBiz instance = null;

    /**
     * 私有构造方法
     *
     * @throws SQLException 数据库连接异常
     */
    private TeacherBiz() throws SQLException {
        teacherDao = TeacherDao.getInstance();
        openDao = OpenDao.getInstance();
        gradeDao = GradeDao.getInstance();
    }

    /**
     * 教师注册方法（预留）
     *
     * @param teacher 教师对象
     * @return 注册成功返回true
     */
    public boolean register(Teacher teacher) throws SQLException {
        if (teacher == null || teacher.getTno() == null || teacher.getTpassword() == null) {
            return false;
        }
        if (teacherDao.exist(teacher.getTno())) {
            return false;
        }
        teacherDao.add(teacher);
        return true;
    }

    /**
     * 教师登录方法
     *
     * @param tno      教师工号
     * @param password 密码
     * @return 登录成功返回true，否则返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean login(String tno, String password) throws SQLException {
        return teacherDao.validate(tno, password);
    }

    /**
     * 显示教师信息
     *
     * @param tno 教师工号
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public void display(String tno) throws OperationFailureException, SQLException {
        if (teacherDao.exist(tno)) {
            Teacher teacher = queryByTno(tno);
            System.out.println("教师信息：");
            System.out.println("工号: " + teacher.getTno());
            System.out.println("姓名: " + teacher.getTname());
            System.out.println("年龄: " + teacher.getTage());
        } else {
            throw new OperationFailureException("教师不存在");
        }
    }

    /**
     * 获取单例实例（线程安全）
     *
     * @return TeacherBiz 实例
     * @throws SQLException 数据库连接异常
     */
    public static synchronized TeacherBiz getInstance() throws SQLException {
        if (instance == null) {
            instance = new TeacherBiz();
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
        return teacherDao.exist(tno);
    }

    /**
     * 添加教师信息
     *
     * @param teacher 教师对象
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师已存在）
     * @throws SQLException              数据库操作异常
     */
    public int add(Teacher teacher) throws OperationFailureException, SQLException {
        if (exist(teacher.getTno())) {
            throw new OperationFailureException("该教师已存在");
        }
        return teacherDao.add(teacher);
    }

    /**
     * 删除教师信息
     *
     * @param tno 教师工号
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public int delete(String tno) throws OperationFailureException, SQLException {
        if (!exist(tno)) {
            throw new OperationFailureException("该教师不存在");
        }
        return teacherDao.delete(tno);
    }

    /**
     * 根据教师工号查询教师信息
     *
     * @param tno 教师工号
     * @return 教师对象
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public Teacher queryByTno(String tno) throws OperationFailureException, SQLException {
        Teacher teacher = teacherDao.queryByTno(tno);
        if (teacher == null) {
            throw new OperationFailureException("该教师不存在");
        }
        return teacher;
    }

    /**
     * 教师注销方法
     * 删除教师及其相关的开课信息和成绩信息
     *
     * @param tno 教师工号
     * @return 注销成功返回true，教师不存在返回false
     * @throws SQLException 数据库操作异常
     */
    public boolean unregister(String tno) throws SQLException {
        if (!exist(tno)) {
            return false;
        }
        teacherDao.delete(tno);
        openDao.deleteByTno(tno);
        gradeDao.deleteByTno(tno);
        return true;
    }

    /**
     * 更新教师信息（姓名和年龄）
     *
     * @param tno   教师工号
     * @param tname 教师姓名
     * @param tage  教师年龄
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public int update(String tno, String tname, int tage) throws OperationFailureException, SQLException {
        if (!exist(tno)) {
            throw new OperationFailureException("该教师不存在");
        }
        Teacher teacher = new Teacher(tno, tname, tage, null);
        return teacherDao.updateInfo(tno, teacher);
    }

    /**
     * 查询所有教师信息
     *
     * @return 教师列表
     * @throws SQLException 数据库操作异常
     */
    public List<Teacher> queryAll() throws SQLException {
        return teacherDao.queryAll();
    }

    /**
     * 更新教师信息（姓名和年龄）
     *
     * @param tno   教师工号
     * @param tname 教师姓名
     * @param tage  教师年龄
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public int updateInfo(String tno, Teacher teacher) throws OperationFailureException, SQLException {
        if (!exist(tno)) {
            throw new OperationFailureException("该教师不存在");
        }
        return teacherDao.updateInfo(tno, teacher);
    }

    /**
     * 更新教师密码
     *
     * @param tno         教师工号
     * @param newPassword 新密码
     * @return 影响的行数
     * @throws OperationFailureException 业务异常（教师不存在）
     * @throws SQLException              数据库操作异常
     */
    public int updatePassword(String tno, String newPassword) throws OperationFailureException, SQLException {
        if (!exist(tno)) {
            throw new OperationFailureException("该教师不存在");
        }
        if (teacherDao.queryPassword(tno).equals(newPassword)) {
            throw new OperationFailureException("新密码不能与旧密码相同");
        }
        return teacherDao.updatePassword(tno, newPassword);
    }


    public List<Teacher> queryAllOpenTeachers() {
        List<Teacher> res=new ArrayList<>();
        res=queryAllOpenTeachers();
        return new ArrayList<>(res);
    }

    public Teacher queryOpenTeacher(String tno) throws SQLException {
        if (!exist(tno)) {
            return null;
        }
        return teacherDao.queryOpenTeacher(tno);
    }

    public List<Teacher> queryAllTeachers() {
        List<Teacher> res=new ArrayList<>();
        res=queryAllTeachers();
        return new ArrayList<>(res);
    }

    public Teacher queryTeacher(String tno) throws SQLException {
        if (!exist(tno)) {
            return null;
        }
        return teacherDao.queryByTno(tno);
    }
}
