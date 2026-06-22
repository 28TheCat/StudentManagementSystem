package com.wyt.view;

import com.wyt.biz.StudentBiz;
import com.wyt.domain.Student;
import com.wyt.exception.MyException;
import com.wyt.util.DisPlayUtil;
import com.wyt.util.OperationUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 学生视图类
 * 负责学生相关的界面展示和用户交互
 */
public class StudentView {
    private static StudentBiz studentBiz;

    static {
        try {
            studentBiz = new StudentBiz();
        } catch (Exception e) {
            throw new RuntimeException("初始化 StudentBiz 失败: " + e.getMessage(), e);
        }
    }

    public static void enterStudentView() throws MyException, IOException {
        while (true) {
            OperationUtil.showStudentMenu();
            int choice = OperationUtil.getIntInput("");

            switch (choice) {
                case 1:
                    addStudentView();
                    break;
                case 2:
                    deleteStudentView();
                    break;
                case 3:
                    updateStudentView();
                    break;
                case 4:
                    queryStudentView();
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

    private static void queryStudentAll() throws MyException, IOException, SQLException {
        List<Student> students = studentBiz.queryAll();
        DisPlayUtil.display(students);
        OperationUtil.pressEnterToContinue();
    }

    private static void queryStudentView() {
        System.out.println("请选择查询方式：");
        System.out.println("1. 按学号查询");
        System.out.println("2. 查询所有学生");
        int queryChoice = OperationUtil.getIntInput("请输入选择：");

        if (queryChoice == 1) {
            String sno = getValidSno();
            try {
                Student student = studentBiz.queryBySno(sno);
                DisPlayUtil.display(student);
            } catch (MyException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else if (queryChoice == 2) {
            try {
                queryStudentAll();
            } catch (MyException | IOException | SQLException e) {
                System.out.println("❌ " + e.getMessage());
            }
            return;
        } else {
            System.out.println("❌ 输入错误，请输入数字 1 或 2！");
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void updateStudentView() {
        String sno = getValidSno();

        try {
            Student existingStudent = studentBiz.queryBySno(sno);
            System.out.println("当前学生信息：");
            DisPlayUtil.display(existingStudent);

            String sname = getValidName();
            int sage = getValidAge();

            int result = studentBiz.update(sno, sage, sname);
            System.out.println("修改成功，影响了" + result + "条记录");
        } catch (MyException | IOException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void addStudentView() {
        String sno = getValidSno();

        String sname = getValidName();
        int sage = getValidAge();

        try {
            Student student = new Student(sname, sno, sage);
            int result = studentBiz.add(student);
            System.out.println("添加成功，影响了" + result + "条记录");
        } catch (MyException | IOException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void deleteStudentView() {
        String sno = getValidSno();

        try {
            Student existingStudent = studentBiz.queryBySno(sno);
            System.out.println("确认删除以下学生？");
            DisPlayUtil.display(existingStudent);

            if (!OperationUtil.confirm("确定删除")) {
                System.out.println("已取消删除");
                OperationUtil.pressEnterToContinue();
                return;
            }

            int result = studentBiz.delete(sno);
            System.out.println("删除成功，影响了" + result + "条记录");
        } catch (MyException | IOException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        OperationUtil.pressEnterToContinue();
    }

    private static String getValidSno() {
        String sno;
        do {
            sno = OperationUtil.getStringInput("请输入学生学号：");
            if (!OperationUtil.isValidSno(sno)) {
                System.out.println("❌ 学号格式错误，请输入6-10位数字！");
            }
        } while (!OperationUtil.isValidSno(sno));
        return sno;
    }

    private static String getValidName() {
        String name;
        do {
            name = OperationUtil.getStringInput("请输入学生姓名：");
            if (!OperationUtil.isValidName(name)) {
                System.out.println("❌ 姓名格式错误，请输入2-10个汉字！");
            }
        } while (!OperationUtil.isValidName(name));
        return name;
    }

    private static int getValidAge() {
        int age;
        do {
            age = OperationUtil.getIntInput("请输入学生年龄：");
            if (!OperationUtil.isValidAge(age)) {
                System.out.println("❌ 年龄范围错误，请输入15-50之间的整数！");
            }
        } while (!OperationUtil.isValidAge(age));
        return age;
    }

}
