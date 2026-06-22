package com.wyt.view;

import com.wyt.biz.CourseBiz;
import com.wyt.biz.GradeBiz;
import com.wyt.biz.StudentBiz;
import com.wyt.biz.TeacherBiz;
import com.wyt.dao.CourseDao;
import com.wyt.exception.OperationFailureException;
import com.wyt.dao.AdministratorDao;
import com.wyt.dao.OpenDao;
import com.wyt.domain.Course;
import com.wyt.domain.Grade;
import com.wyt.domain.Student;
import com.wyt.domain.Teacher;
import com.wyt.util.CommonSearchUtil;
import com.wyt.util.OperationUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * 管理员视图类
 * 提供管理员角色的所有功能界面，包括学生管理、教师管理、课程管理等操作
 */

public class AdministratorView {
    private static Scanner input = null;
    private static StudentBiz studentBiz = null;
    private static CourseBiz courseBiz = null;
    private static TeacherBiz teacherBiz = null;

    static {
        input = OperationUtil.scannerInstance;
        try {
            studentBiz = StudentBiz.getInstance();
            courseBiz = CourseBiz.getInstance();
            teacherBiz = TeacherBiz.getInstance();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void enterMainView(String currentId) throws SQLException, OperationFailureException {
        while (true) {
            System.out.println("管理员主界面[" + currentId + "]");
            outputAdminMainmenu();
            String selection = input.nextLine().toLowerCase();
            switch (selection) {
                case "1":
                    registerCourse();
                    break;
                case "2":
                    unregisterCourse();
                    break;
                case "3":
                    updateCourse();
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
                    unregisterStudent();
                    break;
                case "9":
                    unregisterTeacher();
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
    //注销老师
    private static void unregisterTeacher() throws SQLException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            teacherBiz.unregister(tno);
            System.out.println("工号为" + tno + "的教师注销成功");
            if (!OperationUtil.isContinue("注销教师吗？")) {
                break;
            }
        }
    }
    //注销学生
    private static void unregisterStudent() throws SQLException, OperationFailureException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            try {
                studentBiz.unregister(sno);
                System.out.println("学号为" + sno + "的学生注销成功");
            } catch (OperationFailureException e) {
                System.out.println(e.getLocalizedMessage());
            }
            if (!OperationUtil.isContinue("注销学生吗？")) {
                break;
            }
        }
    }

    // 当更新课程时，不需要判断cno是否为空，若为空，则注册（增加）课程
    private static void updateCourse() throws SQLException, OperationFailureException {
        while (true) {
            System.out.println("请输入需要更新的课程号：");
            String oldCno = input.nextLine();

            // 输入并验证新课程号
            String newCno = OperationUtil.inputAndValidateNotEmpty("新课程号");
            // 输入并验证新课程名
            String newCname = OperationUtil.inputAndValidateNotEmpty("新课程名");
            // 输入新学分，新学分可以为空
            int newCcredit = OperationUtil.inputAndValidateCcredit();
            // 开始更新课程
            courseBiz.updateCourse(oldCno, new Course(newCno, newCname, newCcredit));
            System.out.println("课程操作成功");
            if (!OperationUtil.isContinue("课程更新")) {
                break;
            }
        }
    }
    //注销课程
    private static void unregisterCourse() throws SQLException, OperationFailureException {
        while (true) {
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            courseBiz.unregister(cno);
            System.out.println("课程号为" + cno + "的课程注销成功");
            if (!OperationUtil.isContinue("注销课程吗？")) {
                break;
            }
        }
    }
    //注册课程
    private static void registerCourse() throws SQLException, OperationFailureException {
        while (true) {
            // 输入并验证课程号
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            if (CourseDao.getInstance().exist(cno)) {
                System.out.println("该课程号已经注册，请重新操作");
                continue;
            }
            // 输入并验证课程名
            String cname = OperationUtil.inputAndValidateNotEmpty("课程名");
            // 输入学分，学分可以为空
            int ccredit = OperationUtil.inputAndValidateCcredit();
            courseBiz.registerCourse(new Course(cno, cname, ccredit));
            System.out.println("课程注册成功");
            if (!OperationUtil.isContinue("课程注册")) {
                break;
            }
        }
    }

    private static void outputAdminMainmenu() {
        System.out.println("__________________________________________________________");
        System.out.print("1.注册课程；");
        System.out.print("2.注销课程；");
        System.out.println("3.修改课程；");
        System.out.println("4.查询学生：41-所有选课学生；42-选课学生；43-所有学生；44-学生；");
        System.out.println("5.查询课程：51-所有开课课程；52-开课课程；53-所有课程；54-课程；");
        System.out.println("6.查询成绩：61-单人单教师单科成绩；62-单人所有成绩；63-单科所有人成绩；");
        System.out.println("7.查询教师：71-所有开课教师；72-开课教师；73-所有教师；74-教师；");
        System.out.print("8.注销学生；");
        System.out.print("9.注销教师；");
        System.out.print("0.登出；");
        System.out.println("q.关闭；");
        System.out.println("__________________________________________________________");
        System.out.println("请选择(有二级菜单的需要选二级菜单)：");
    }

}
