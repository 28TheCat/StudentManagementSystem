package com.wyt.util;

import com.wyt.domain.Course;
import com.wyt.domain.Grade;
import com.wyt.domain.Student;

import java.util.ArrayList;
import java.util.List;

/**
 * 测试数据生成器
 * 用于生成初始测试数据
 */
public class TestDataGenerator {

    /**
     * 生成学生测试数据
     * @return 学生列表
     */
    public static List<Student> generateStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("张三", "2024001", 18));
        students.add(new Student("李四", "2024002", 19));
        students.add(new Student("王五", "2024003", 18));
        students.add(new Student("赵六", "2024004", 20));
        students.add(new Student("钱七", "2024005", 19));
        return students;
    }

    /**
     * 生成课程测试数据
     * @return 课程列表
     */
    public static List<Course> generateCourses() {
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("高等数学", "MATH001", 4));
        courses.add(new Course("大学英语", "ENG001", 3));
        courses.add(new Course("计算机基础", "CS001", 3));
        courses.add(new Course("数据结构", "CS002", 4));
        courses.add(new Course("操作系统", "CS003", 3));
        return courses;
    }

    /**
     * 生成成绩测试数据
     * @return 成绩列表
     */
    public static List<Grade> generateGrades() {
        List<Grade> grades = new ArrayList<>();
        grades.add(new Grade("2024001", "MATH001", 92));
        grades.add(new Grade("2024001", "ENG001", 85));
        grades.add(new Grade("2024001", "CS001", 88));
        grades.add(new Grade("2024002", "MATH001", 78));
        grades.add(new Grade("2024002", "ENG001", 90));
        grades.add(new Grade("2024002", "CS002", 82));
        grades.add(new Grade("2024003", "MATH001", 85));
        grades.add(new Grade("2024003", "CS001", 95));
        grades.add(new Grade("2024004", "ENG001", 76));
        grades.add(new Grade("2024004", "CS003", 88));
        grades.add(new Grade("2024005", "MATH001", 90));
        grades.add(new Grade("2024005", "CS002", 85));
        return grades;
    }

    /**
     * 主方法，运行生成测试数据
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        try {
            SerializeUtil.filename = "src/main/resources/data/students.data";
            SerializeUtil.serialize(generateStudents());
            System.out.println("✓ 学生数据生成成功");

            SerializeUtil.filename = "src/main/resources/data/courses.data";
            SerializeUtil.serialize(generateCourses());
            System.out.println("✓ 课程数据生成成功");

            SerializeUtil.filename = "src/main/resources/data/grades.data";
            SerializeUtil.serialize(generateGrades());
            System.out.println("✓ 成绩数据生成成功");

            System.out.println("\n测试数据生成完成！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}