package com.wyt.view;

import com.wyt.biz.*;
import com.wyt.dao.AdministratorDao;
import com.wyt.dao.OpenDao;
import com.wyt.dao.StudentDao;
import com.wyt.dao.TeacherDao;
import com.wyt.domain.*;
import com.wyt.exception.OperationFailureException;
import com.wyt.util.CommonSearchUtil;
import com.wyt.util.OperationUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class TeacherView {
    private static Scanner input = null;

    private static TeacherBiz teacherBiz = null;
    private static GradeBiz gradeBiz = null;
    private static OpenBiz openBiz = null;

    private static String currentTno = null;

    static {
        input = OperationUtil.scannerInstance;
        try {
            teacherBiz = TeacherBiz.getInstance();
            gradeBiz = GradeBiz.getInstance();
            openBiz = OpenBiz.getInstance();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void enterMainView(String tno) throws SQLException, OperationFailureException {
        currentTno = tno;
        while (true) {
            System.out.println("教师主界面[" + currentTno + "]");
            outputTeacherMainmenu();
            String selection = input.nextLine().toLowerCase();
            switch (selection) {
                case "1":
                    openCourse();
                    break;
                case "2":
                    updateScore();
                    break;
                case "3":
                    updatePassword();
                    break;
                case "41":
                    CommonSearchUtil.searchAllStudentsOfSelectedCourse();
                    break;
                case "42":
                    CommonSearchUtil.searchStudentOfSelectedCourse();
                    break;
                case "43":
                    CommonSearchUtil.searchAllStudents();
                    break;
                case "44":
                    CommonSearchUtil.searchStudent();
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
                    CommonSearchUtil.searchGradeBySnoTnoCno();
                    break;
                case "62":
                    CommonSearchUtil.searchAllGradesBySno();
                    break;
                case "63":
                    CommonSearchUtil.searchAllGradesByCno();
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
                    displaySelfInfo();
                    break;
                case "9":
                    updateSelfInfo();
                    break;
                case "0":
                    return;// 返回初始界面
                case "q":
                    OperationUtil.exit();// 退出系统
                case "4":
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

    // 修改个人资料
    private static void updateSelfInfo() throws SQLException, OperationFailureException {
        String tname = OperationUtil.inputAndValidateNotEmpty("姓名");
        int tage = OperationUtil.inputAndValidateTeacherAge();
        try {
            teacherBiz.updateInfo(currentTno, new Teacher(currentTno, tname, tage));
            System.out.println("个人资料更新成功");
        } catch (OperationFailureException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    // 显示个人信息
    private static void displaySelfInfo() throws SQLException {
        try {
            teacherBiz.display(currentTno);
        } catch (OperationFailureException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    // 修改密码
    private static void updatePassword() throws SQLException, OperationFailureException {
        String tpassword = OperationUtil.inputAndValidateNotEmpty("密码");
        OperationUtil.validatePasswordAgain(tpassword);
        try {
            teacherBiz.updatePassword(currentTno, tpassword);
            System.out.println("密码修改成功");
        } catch (OperationFailureException e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    // 录入或修改成绩：只能录入或修改自己带的课程里的学生成绩
    private static void updateScore() throws SQLException, OperationFailureException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            int score = OperationUtil.inputAndValidateScore();
            gradeBiz.inputScore(sno, currentTno, cno, score);
            System.out.println("成绩录入成功");
            if (!OperationUtil.isContinue("录入或修改成绩")) {
                break;
            }
        }
    }

    // 开课
    private static void openCourse() throws SQLException, OperationFailureException {
        while (true) {
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            try {
                openBiz.open(currentTno, cno);
                System.out.println("开课成功");
            } catch (OperationFailureException e) {
                System.out.println(e.getLocalizedMessage());
            }
            if (!OperationUtil.isContinue("开课")) {
                break;
            }
        }
    }

    private static void outputTeacherMainmenu() {
        System.out.println("__________________________________________________________");
        System.out.print("1.开课；");
        System.out.print("2.录入(修改)成绩；");
        System.out.println("3.修改密码；");
        System.out.println("4.查询学生：41-所有选课学生；42-选课学生；43-所有学生；44-学生；        ");
        System.out.println("5.查询课程：51-所有开课课程；52-开课课程；53-所有课程；54-课程；");
        System.out.println("6.查询成绩：61-单人单教师单科成绩；62-单人所有成绩；63-单科所有人成绩；");
        System.out.println("7.查询教师：71-所有开课教师；72-开课教师；73-所有教师；74-教师；");
        System.out.print("8.显示个人资料；");
        System.out.print("9.修改个人资料；");
        System.out.print("0.登出；");
        System.out.println("q.关闭；");
        System.out.println("__________________________________________________________");
        System.out.println("请选择：(有二级菜单的需要选二级菜单)");
    }

}
