package com.wyt.view;

import com.wyt.biz.*;
import com.wyt.dao.OpenDao;
import com.wyt.domain.*;
import com.wyt.exception.OperationFailureException;
import com.wyt.util.CommonSearchUtil;
import com.wyt.util.DisplayUtil;
import com.wyt.util.OperationUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * 学生视图类
 * 提供学生角色的所有功能界面，包括登录、选课、退选、查询等操作
 */
public class StudentView {
    private static Scanner input = null;

    private static StudentBiz studentBiz = null;
    private static GradeBiz gradeBiz = null;

    private static String currentSno = null;

    static {
        input = OperationUtil.scannerInstance;
        try {
            studentBiz = StudentBiz.getInstance();
            gradeBiz = GradeBiz.getInstance();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void enterMainView(String sno) throws SQLException, OperationFailureException {// sno:当前登录的sno
        currentSno = sno;
        while (true) {
            System.out.println("学生主界面[" + currentSno + "]");
            outputStudentMainmenu();
            String selection = input.nextLine().toLowerCase();
            switch (selection) {
                case "1":
                    selectCourse();
                    break;
                case "2":
                    unselectCourse();
                    break;
                case "3":
                    displaySelfInfo();
                    break;
                case "4":
                    updateSelfInfo();
                    break;
                case "51":
                    CommonSearchUtil.searchAllOpenedCourses();
                    break;
                case "52":
                    CommonSearchUtil.searchOpenedCourse();
                    break;
                case "53":
                    CommonSearchUtil.searchAllCourses();
                    break;
                case "54":
                    CommonSearchUtil.searchCourse();
                    break;
                case "61":
                    searchGradeBySnoTnoCno();
                    break;
                case "62":
                    searchAllGradesBySno();
                    break;
                case "71":
                    CommonSearchUtil.searchAllOpenedTeachers();
                    break;
                case "72":
                    CommonSearchUtil.searchOpenedTeacher();
                    break;
                case "73":
                    CommonSearchUtil.searchAllTeachers();
                    break;
                case "74":
                    CommonSearchUtil.searchTeacher();
                    break;
                case "8":
                    updatePassword();
                    break;
                case "0":
                    return;// 返回初始界面
                case "q":
                    OperationUtil.exit();// 退出系统
                case "5":
                case "6":
                case "7":
                    System.out.println("输入错误，请选择二级菜单");
                    break;
                default:
                    System.out.println("输入错误");
                    break;
            }
            System.out.println();
        }
    }

    // 修改密码
    private static void updatePassword() throws SQLException, OperationFailureException {
        String spassword = OperationUtil.inputAndValidateNotEmpty("密码");
        OperationUtil.validatePasswordAgain(spassword);
        try {
            studentBiz.updatePassword(currentSno, spassword);
            System.out.println("密码修改成功");
        } catch (OperationFailureException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    // 查询当前学生所有科目成绩单
    private static void searchAllGradesBySno() throws SQLException, OperationFailureException {
        List<Grade> gradeList = gradeBiz.queryAllGradesBySno(currentSno);
        if (gradeList.isEmpty()) {
            System.out.println(CommonSearchUtil.NO_RECORD);
        } else {
            DisplayUtil.displayList(gradeList, currentSno + "所有科目成绩");
        }
    }

    // 查询当前学生选修的某个教师某门课成绩
    private static void searchGradeBySnoTnoCno() throws SQLException, OperationFailureException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            Grade grade = gradeBiz.queryGradeBySnoTnoCno(currentSno, tno, cno);
            if (grade == null) {
                System.out.println(CommonSearchUtil.NO_RECORD);
            } else {
                System.out.println(grade);
            }
            if (!OperationUtil.isContinue("当前学生选修的某个教师某门课成绩")) {
                break;
            }
        }
    }

    // 更新个人资料
    private static void updateSelfInfo() throws SQLException, OperationFailureException {
        String sname = OperationUtil.inputAndValidateNotEmpty("姓名");
        System.out.println("请输入性别");
        String ssex = input.nextLine();
        studentBiz.updateInfo(currentSno, new Student(currentSno, sname, ssex));
        System.out.println("个人资料修改成功");
    }

    // 显示个人资料
    private static void displaySelfInfo() throws SQLException {
        try {
            studentBiz.display(currentSno);
        } catch (OperationFailureException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    // 退选课程
    private static void unselectCourse() throws SQLException, OperationFailureException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            gradeBiz.unselectCourse(currentSno, tno, cno);
            System.out.println("退选成功");
            if (!OperationUtil.isContinue("退选课程")) {
                break;
            }
        }
    }

    // 选课
    private static void selectCourse() throws SQLException, OperationFailureException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            gradeBiz.selectCourse(currentSno, tno, cno);
            System.out.println("选课成功");
            if (!OperationUtil.isContinue("选课")) {
                break;
            }
        }
    }

    private static void outputStudentMainmenu() {
        System.out.println("__________________________________________________________");
        System.out.print("1.选课；");
        System.out.print("2.退选；");
        System.out.print("3.显示个人资料；");
        System.out.println("4.修改个人资料；");
        System.out.println("5.查询课程：51-所有开课课程；52-开课课程；53-所有课程；54-课程；");
        System.out.println("6.查询成绩：61-单科单教师成绩；62-所有成绩；");
        System.out.println("7.查询教师：71-所有开课教师；72-开课教师；73-所有教师；74-教师；");
        System.out.print("8.修改密码；");
        System.out.print("0.登出；");
        System.out.println("q.关闭；");
        System.out.println("__________________________________________________________");
        System.out.println("请选择：(有二级菜单的需要选二级菜单)");
    }

}
