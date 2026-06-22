package com.wyt.view;

import com.wyt.biz.GradeBiz;
import com.wyt.domain.Grade;
import com.wyt.exception.MyException;
import com.wyt.util.DisPlayUtil;
import com.wyt.util.OperationUtil;

import java.sql.SQLException;
import java.util.List;

/**
 * 成绩视图类
 * 负责成绩相关的界面展示和用户交互
 */
public class GradeView {
    private static GradeBiz gradeBiz;

    static {
        try {
            gradeBiz = new GradeBiz();
        } catch (Exception e) {
            throw new RuntimeException("初始化 GradeBiz 失败: " + e.getMessage(), e);
        }
    }

    public static void enterGradeView() throws MyException, SQLException {
        while (true) {
            OperationUtil.showGradeMenu();
            int choice = OperationUtil.getIntInput("");

            switch (choice) {
                case 1:
                    addGradeView();
                    break;
                case 2:
                    deleteGradeView();
                    break;
                case 3:
                    updateGradeView();
                    break;
                case 4:
                    queryGradeView();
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

    private static void addGradeView() {
        String sno = getValidSno();
        String cno = getValidCno();
        int score = OperationUtil.getScoreInput("请输入成绩：");

        try {
            Grade grade = new Grade(sno, cno, score);
            int result = gradeBiz.add(grade);
            System.out.println("添加成功，影响了" + result + "条记录");
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void deleteGradeView() {
        String sno = getValidSno();
        String cno = getValidCno();

        try {
            Grade existingGrade = gradeBiz.queryBySnoAndCno(sno, cno);
            if (existingGrade == null) {
                System.out.println("❌ 成绩记录不存在");
                OperationUtil.pressEnterToContinue();
                return;
            }

            System.out.println("确认删除以下成绩？");
            DisPlayUtil.display(existingGrade);

            if (!OperationUtil.confirm("确定删除")) {
                System.out.println("已取消删除");
                OperationUtil.pressEnterToContinue();
                return;
            }

            int result = gradeBiz.delete(sno, cno);
            System.out.println("删除成功，影响了" + result + "条记录");
        } catch (SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void updateGradeView() {
        String sno = getValidSno();
        String cno = getValidCno();

        try {
            Grade existingGrade = gradeBiz.queryBySnoAndCno(sno, cno);
            if (existingGrade == null) {
                System.out.println("❌ 成绩记录不存在");
                OperationUtil.pressEnterToContinue();
                return;
            }

            System.out.println("当前成绩信息：");
            DisPlayUtil.display(existingGrade);

            int score = OperationUtil.getScoreInput("请输入新成绩：");

            int result = gradeBiz.update(sno, cno, score);
            System.out.println("修改成功，影响了" + result + "条记录");
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
        }
        OperationUtil.pressEnterToContinue();
    }

    private static void queryGradeView() {
        System.out.println("请选择查询方式：");
        System.out.println("1. 按学号查询");
        System.out.println("2. 按课程号查询");
        System.out.println("3. 查询所有成绩");
        int queryChoice = OperationUtil.getIntInput("请输入选择：");

        try {
            if (queryChoice == 1) {
                String sno = getValidSno();
                List<Grade> grades = gradeBiz.queryBySno(sno);
                DisPlayUtil.display(grades);
            } else if (queryChoice == 2) {
                String cno = getValidCno();
                List<Grade> grades = gradeBiz.queryByCno(cno);
                DisPlayUtil.display(grades);
            } else if (queryChoice == 3) {
                List<Grade> grades = gradeBiz.queryAll();
                DisPlayUtil.display(grades);
            } else {
                System.out.println("❌ 输入错误，请输入数字 1-3！");
            }
        } catch (MyException | SQLException e) {
            System.out.println("❌ " + e.getMessage());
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
}
