package com.wyt.dao;

import com.wyt.domain.Grade;
import com.wyt.util.PropertiesUtil;
import com.wyt.util.SerializeUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 成绩数据访问对象
 * 负责成绩数据的持久化操作，包括增删改查和级联操作
 */
public class GradeDao {
    /** 成绩列表缓存，使用静态变量实现内存共享 */
    private static List<Grade> grades;

    /** 学生数据访问对象，用于验证学号是否存在 */
    private final StudentDao studentDao;

    /** 课程数据访问对象，用于验证课程号是否存在 */
    private final CourseDao courseDao;

    /** 成绩数据文件路径，从配置文件读取 */
    private static final String FILENAME = PropertiesUtil.getProperty("grade_filepath");

    /**
     * 构造方法，初始化成绩数据
     * @throws IOException 文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    public GradeDao() throws IOException, ClassNotFoundException {
        if (grades == null) {
            grades = new ArrayList<>();
        }
        studentDao = new StudentDao();
        courseDao = new CourseDao();
        SerializeUtil.filename = FILENAME;
        loadGrades();
    }

    /**
     * 从文件加载成绩数据
     * 如果文件不存在则创建新文件，文件为空则保持空列表
     * @throws IOException 文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    private void loadGrades() throws IOException, ClassNotFoundException {
        File file = new File(FILENAME);
        if (!file.exists()) {
            file.createNewFile();
            return;
        }

        Object obj = SerializeUtil.deserialize();
        if (obj != null && obj instanceof List<?>) {
            grades = (List<Grade>) obj;
        }
    }

    /**
     * 添加成绩记录
     * @param grade 成绩对象
     * @return 成功返回1，失败返回0
     */
    public int add(Grade grade) {
        if (grade == null) {
            return 0;
        }

        if (studentDao.queryBySno(grade.getSno()) == null) {
            System.out.println("学号不存在，添加失败！");
            return 0;
        }

        grades.add(grade);
        return save() ? 1 : 0;
    }

    /**
     * 根据学号删除所有成绩记录（级联删除）
     * 当删除学生时，需要同时删除该学生的所有成绩
     * @param sno 学号
     * @return 成功返回1，失败返回0
     */
    public int deleteAll(String sno) {
        if (studentDao.queryBySno(sno) == null) {
            System.out.println("学号不存在，删除失败！");
            return 0;
        }

        grades.removeIf(grade -> grade.getSno().equals(sno));
        return save() ? 1 : 0;
    }

    /**
     * 根据课程号删除成绩记录（级联删除）
     * 当删除课程时，需要同时删除该课程的所有成绩
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     */
    public int deleteByCno(String cno) {
        if (courseDao.queryByCno(cno) == null) {
            System.out.println("课程不存在，删除失败！");
            return 0;
        }

        grades.removeIf(grade -> grade.getCno().equals(cno));
        return save() ? 1 : 0;
    }

    /**
     * 根据学号和课程号删除成绩记录
     * @param sno 学号
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     */
    public int deleteBySnoAndCno(String sno, String cno) {
        boolean removed = grades.removeIf(grade -> 
            grade.getSno().equals(sno) && grade.getCno().equals(cno));
        return removed && save() ? 1 : 0;
    }

    /**
     * 更新成绩信息
     * 根据学号和课程号定位成绩记录并更新分数
     * @param grade 包含更新信息的成绩对象
     * @return 成功返回1，失败返回0
     */
    public int update(Grade grade) {
        if (courseDao.queryByCno(grade.getCno()) == null) {
            System.out.println("课程不存在，更新失败！");
            return 0;
        }

        if (studentDao.queryBySno(grade.getSno()) == null) {
            System.out.println("学号不存在，更新失败！");
            return 0;
        }

        for (Grade existingGrade : grades) {
            if (Objects.equals(existingGrade.getCno(), grade.getCno())
                    && Objects.equals(existingGrade.getSno(), grade.getSno())) {
                existingGrade.setScore(grade.getScore());
                save();
                return 1;
            }
        }

        System.out.println("成绩记录不存在，更新失败！");
        return 0;
    }

    /**
     * 查询所有成绩记录
     * @return 成绩列表
     */
    public List<Grade> queryAll() {
        return new ArrayList<>(grades);
    }

    /**
     * 根据学号查询成绩列表
     * @param sno 学号
     * @return 该学生的成绩列表
     */
    public List<Grade> queryBySno(String sno) {
        List<Grade> result = new ArrayList<>();
        for (Grade grade : grades) {
            if (grade.getSno().equals(sno)) {
                result.add(grade);
            }
        }
        return result;
    }

    /**
     * 根据课程号查询成绩列表
     * @param cno 课程号
     * @return 该课程的成绩列表
     */
    public List<Grade> queryByCno(String cno) {
        List<Grade> result = new ArrayList<>();
        for (Grade grade : grades) {
            if (grade.getCno().equals(cno)) {
                result.add(grade);
            }
        }
        return result;
    }

    /**
     * 根据学号和课程号查询成绩
     * @param sno 学号
     * @param cno 课程号
     * @return 成绩对象，不存在返回null
     */
    public Grade queryBySnoAndCno(String sno, String cno) {
        for (Grade grade : grades) {
            if (grade.getSno().equals(sno) && grade.getCno().equals(cno)) {
                return grade;
            }
        }
        return null;
    }

    /**
     * 保存成绩数据到文件
     * @return 保存成功返回true，失败返回false
     */
    private boolean save() {
        try {
            SerializeUtil.filename = FILENAME;
            SerializeUtil.serialize(grades);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}