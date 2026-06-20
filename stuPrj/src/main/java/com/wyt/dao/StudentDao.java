package com.wyt.dao;

import com.wyt.domain.Student;
import com.wyt.util.PropertiesUtil;
import com.wyt.util.SerializeUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 学生数据访问对象
 * 负责学生数据的持久化操作
 */
public class StudentDao {
    /**
     * 学生列表缓存
     */
    private static List<Student> students;
    /**
     * 学生数据文件路径
     */
    private static final String FILENAME = PropertiesUtil.getProperty("student_filepath");

    /**
     * 构造方法，初始化学生数据
     *
     * @throws IOException            文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    @SuppressWarnings("unchecked")
    public StudentDao() throws IOException, ClassNotFoundException {
        // 初始化学生列表
        if (students == null) {
            students = new ArrayList<>();
        }

        // 设置序列化文件路径
        SerializeUtil.filename = FILENAME;

        // 加载已保存的学生数据
        loadStudents();
    }

    /**
     * 从文件加载学生数据
     *
     * @throws IOException            文件操作异常
     * @throws ClassNotFoundException 类加载异常
     */
    private void loadStudents() throws IOException, ClassNotFoundException {
        File file = new File(FILENAME);
        if (!file.exists()) {
            file.createNewFile();
            return;
        }

        Object obj = SerializeUtil.deserialize();
        if (obj != null && obj instanceof List) {
            students = (List<Student>) obj;
        }
    }

    /**
     * 添加学生
     *
     * @param student 学生对象
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int add(Student student) throws IOException {
        if (student == null) {
            return 0;
        }

        // 检查学号是否已存在
        if (queryBySno(student.getSno()) != null) {
            System.out.println("学号已存在，添加失败！");
            return 0;
        }

        students.add(student);
        return save() ? 1 : 0;
    }

    /**
     * 根据学号删除学生
     *
     * @param sno 学号
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int delete(String sno) throws IOException {
        Student student = queryBySno(sno);
        if (student == null) {
            System.out.println("学号不存在，删除失败！");
            return 0;
        }

        students.remove(student);
        return save() ? 1 : 0;
    }

    /**
     * 更新学生信息
     *
     * @param sno,name
     * @return 成功返回1，失败返回0
     * @throws IOException 文件操作异常
     */
    public int update(String sno, int sage, String name) throws IOException {
        Student studentOld = queryBySno(sno);
        if (studentOld == null) {
            System.out.println("学号不存在，更新失败！");
            return 0;
        }


        studentOld.setName(name);
        studentOld.setSage(sage);
        return save() ? 1 : 0;
    }

    /**
     * 根据学号查询学生
     *
     * @param sno 学号
     * @return 学生对象，不存在返回null
     */
    public Student queryBySno(String sno) {
        if (sno == null || sno.isEmpty()) {
            return null;
        }

        for (Student student : students) {
            if (student.getSno().equals(sno)) {
                return student;
            }
        }
        return null;
    }

    /**
     * 根据姓名查询学生列表
     *
     * @param name 学生姓名
     * @return 学生列表
     */
    public List<Student> queryByName(String name) {
        List<Student> result = new ArrayList<>();
        if (name == null || name.isEmpty()) {
            return result;
        }

        for (Student student : students) {
            if (student.getName().contains(name)) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * 查询所有学生
     *
     * @return 所有学生列表
     */
    public List<Student> queryAll() {
        return new ArrayList<>(students);
    }


    /**
     * 保存学生数据到文件
     *
     * @return 保存成功返回true，失败返回false
     * @throws IOException 文件操作异常
     */
    private boolean save() throws IOException {
        try {
            SerializeUtil.filename = FILENAME;
            SerializeUtil.serialize(students);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
