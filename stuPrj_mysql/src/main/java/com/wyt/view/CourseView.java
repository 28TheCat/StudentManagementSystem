package com.wyt.view;

import com.wyt.biz.CourseBiz;
import com.wyt.domain.Course;
import com.wyt.exception.MyException;
import com.wyt.util.DisPlayUtil;
import com.wyt.util.OperationUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 课程视图类
 * 负责课程相关的界面展示和用户交互
 */
public class CourseView {
    private static CourseBiz courseBiz;

    static {
        try {
            courseBiz = CourseBiz.getInstance();
        } catch (Exception e) {
            throw new RuntimeException("初始化 CourseBiz 失败: " + e.getMessage(), e);
        }
    }

    public static void enterCourseView() throws MyException, IOException {
        while (true) {
            OperationUtil.showCourseMenu();
            int choice = OperationUtil.getIntInput("");

            switch (choice) {
                case 1:
                    addCourseView();
                    break;
                case 2:
                    deleteCourseView();
                    break;
                case 3:
                    updateCourseView();
                    break;
                case 4:
                    queryCourseView();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ 输入错误，请输入数字 1-5！");
                    OperationUtil.pressEnterToContinue();
                    continue;
            }
        }
    }

    private static void addCourseView() {
        String cno = getValidCno();
        String cname = getValidName();
        int ccredit = getValidCredit();

        try {
            Course course = new Course(cname, cno, ccredit);
            int result = courseBiz.add(course);
            System.out.println("添加成功，影响了" + result + "条记录");
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void deleteCourseView() {
        String cno = getValidCno();

        try {
            Course existingCourse = courseBiz.queryByCno(cno);
            System.out.println("确认删除以下课程？");
            DisPlayUtil.display(existingCourse);

            if (!OperationUtil.confirm("确定删除")) {
                System.out.println("已取消删除");
                OperationUtil.pressEnterToContinue();
                return;
            }

            int result = courseBiz.delete(cno);
            System.out.println("删除成功，影响了" + result + "条记录");
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void updateCourseView() {
        String cno = getValidCno();

        try {
            Course existingCourse = courseBiz.queryByCno(cno);
            System.out.println("当前课程信息：");
            DisPlayUtil.display(existingCourse);

            String cname = getValidName();
            int ccredit = getValidCredit();

            int result = courseBiz.update(cno, cname, ccredit);
            System.out.println("修改成功，影响了" + result + "条记录");
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void queryCourseView() {
        System.out.println("请选择查询方式：");
        System.out.println("1. 按课程号查询");
        System.out.println("2. 按课程名称查询");
        System.out.println("3. 查询所有课程");
        int queryChoice = OperationUtil.getIntInput("请输入选择：");

        try {
            if (queryChoice == 1) {
                String cno = getValidCno();
                Course course = courseBiz.queryByCno(cno);
                DisPlayUtil.display(course);
            } else if (queryChoice == 2) {
                String cname = OperationUtil.getStringInput("请输入课程名称：");
                List<Course> courses = courseBiz.queryByName(cname);
                DisPlayUtil.display(courses);
            } else if (queryChoice == 3) {
                List<Course> courses = courseBiz.queryAll();
                DisPlayUtil.display(courses);
            } else {
                System.out.println("❌ 输入错误，请输入数字 1-3！");
            }
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static String getValidCno() {
        String cno;
        do {
            cno = OperationUtil.getStringInput("请输入课程号：");
            if (!OperationUtil.isValidCno(cno)) {
                System.out.println("❌ 课程号格式错误，请输入以C开头后跟3位数字（如C001）！");
            }
        } while (!OperationUtil.isValidCno(cno));
        return cno;
    }

    private static String getValidName() {
        String name;
        do {
            name = OperationUtil.getStringInput("请输入课程名称：");
            if (!OperationUtil.isValidName(name)) {
                System.out.println("❌ 课程名称格式错误，请输入2-10个汉字！");
            }
        } while (!OperationUtil.isValidName(name));
        return name;
    }

    private static int getValidCredit() {
        int credit;
        do {
            credit = OperationUtil.getIntInput("请输入课程学分：");
            if (!OperationUtil.isValidCredit(credit)) {
                System.out.println("❌ 学分范围错误，请输入1-10之间的整数！");
            }
        } while (!OperationUtil.isValidCredit(credit));
        return credit;
    }
}
