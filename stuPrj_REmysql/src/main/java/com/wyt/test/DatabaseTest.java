package com.wyt.test;

import com.wyt.biz.CourseBiz;
import com.wyt.biz.GradeBiz;
import com.wyt.biz.StudentBiz;
import com.wyt.domain.Course;
import com.wyt.domain.Grade;
import com.wyt.domain.Student;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.List;

/**
 * 数据库连接和基本功能测试类
 * 用于验证系统核心功能是否正常工作
 */
public class DatabaseTest {

    /**
     * 测试主方法
     * 执行一系列测试用例，验证学生、课程、成绩等核心功能
     *
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        System.out.println("========== 数据库测试开始 ==========\n");

        try {
            // 测试1: 添加学生
            System.out.println("【测试1】添加学生...");
            StudentBiz studentBiz = StudentBiz.getInstance();
            Student student = new Student("张三", "2024001", "男", "000000");
            int result = studentBiz.add(student);
            System.out.println("✅ 添加学生成功，影响行数: " + result);

            // 测试2: 查询学生
            System.out.println("\n【测试2】查询学生...");
            Student s = studentBiz.queryStudentBySno("2024001");
            System.out.println("✅ 查询结果: " + s);

            // 测试3: 查询所有学生
            System.out.println("\n【测试3】查询所有学生...");
            List<Student> students = studentBiz.queryAllStudents();
            System.out.println("✅ 学生总数: " + students.size());
            for (Student stu : students) {
                System.out.println("   - " + stu);
            }

            // 测试4: 添加课程
            System.out.println("\n【测试4】添加课程...");
            CourseBiz courseBiz = CourseBiz.getInstance();
            Course course = new Course("Java编程", "C001", 4);
            result = courseBiz.add(course);
            System.out.println("✅ 添加课程成功，影响行数: " + result);

            // 测试5: 查询所有课程
            System.out.println("\n【测试5】查询所有课程...");
            List<Course> courses = courseBiz.queryAll();
            System.out.println("✅ 课程总数: " + courses.size());
            for (Course c : courses) {
                System.out.println("   - " + c);
            }

            // 测试6: 添加成绩
            System.out.println("\n【测试6】添加成绩...");
            GradeBiz gradeBiz = GradeBiz.getInstance();
            Grade grade = new Grade("2024001", "C001", 85);
            result = gradeBiz.add(grade);
            System.out.println("✅ 添加成绩成功，影响行数: " + result);

            // 测试7: 查询学生成绩
            System.out.println("\n【测试7】查询学生成绩...");
            List<Grade> grades = gradeBiz.queryBySno("2024001");
            System.out.println("✅ 成绩记录数: " + grades.size());
            for (Grade g : grades) {
                System.out.println("   - " + g);
            }

            // 测试8: 查询所有成绩
            System.out.println("\n【测试8】查询所有成绩...");
            grades = gradeBiz.queryAll();
            System.out.println("✅ 总成绩记录数: " + grades.size());
            for (Grade g : grades) {
                System.out.println("   - " + g);
            }

            System.out.println("\n========== 所有测试通过！ ==========");

        } catch (OperationFailureException e) {
            System.out.println("❌ 业务异常: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ 数据库异常: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("❌ 系统异常: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
