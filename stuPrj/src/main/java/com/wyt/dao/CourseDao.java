package com.wyt.dao;

import com.wyt.domain.Course;
import com.wyt.util.PropertiesUtil;
import com.wyt.util.SerializeUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 课程数据访问对象
 * 负责课程数据的持久化操作
 */
public class CourseDao {
    /** 课程列表缓存 */
    private static List<Course> courses;
    /** 课程数据文件路径 */
    private static final String FILENAME = PropertiesUtil.getProperty("course_filepath");

    /**
     * 构造方法，初始化课程数据
     * @throws IOException 文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    public CourseDao() throws IOException, ClassNotFoundException {
        if (courses == null) {
            courses = new ArrayList<>();
        }
        SerializeUtil.filename = FILENAME;
        loadCourses();
    }

    /**
     * 从文件加载课程数据
     * @throws IOException 文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    private void loadCourses() throws IOException, ClassNotFoundException {
        File file = new File(FILENAME);
        if (!file.exists()) {
            file.createNewFile();
            return;
        }

        Object obj = SerializeUtil.deserialize();
        if (obj != null && obj instanceof List) {
            courses = (List<Course>) obj;
        }
    }

    /**
     * 添加课程
     * @param course 课程对象
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int add(Course course) throws IOException {
        if (course == null) {
            return 0;
        }

        if (queryByCno(course.getCno()) != null) {
            System.out.println("课程号已存在，添加失败！");
            return 0;
        }

        courses.add(course);
        return save() ? 1 : 0;
    }

    /**
     * 根据课程号删除课程
     * @param cno 课程号
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int delete(String cno) throws IOException {
        Course course = queryByCno(cno);
        if (course == null) {
            System.out.println("课程号不存在，删除失败！");
            return 0;
        }

        courses.remove(course);
        return save() ? 1 : 0;
    }

    /**
     * 更新课程信息
     * @param cno 课程号
     * @param cname 课程名称
     * @param ccredit 课程学分
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int update(String cno, String cname, int ccredit) throws IOException {
        Course course = queryByCno(cno);
        if (course == null) {
            System.out.println("课程号不存在，更新失败！");
            return 0;
        }

        course.setCname(cname);
        course.setCcredit(ccredit);
        return save() ? 1 : 0;
    }

    /**
     * 根据课程号查询课程
     * @param cno 课程号
     * @return 课程对象，不存在返回null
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
     * @param cname 课程名称
     * @return 课程列表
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
     * @return 所有课程列表
     */
    public List<Course> queryAll() {
        return new ArrayList<>(courses);
    }

    /**
     * 获取课程总数
     * @return 课程总数
     */
    public int getCount() {
        return courses.size();
    }

    /**
     * 保存课程数据到文件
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