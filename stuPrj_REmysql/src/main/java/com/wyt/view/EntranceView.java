package com.wyt.view;

import com.wyt.biz.StudentBiz;
import com.wyt.biz.TeacherBiz;
import com.wyt.dao.AdministratorDao;
import com.wyt.dao.StudentDao;
import com.wyt.dao.TeacherDao;
import com.wyt.domain.Student;
import com.wyt.domain.Teacher;
import com.wyt.exception.OperationFailureException;
import com.wyt.util.OperationUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class EntranceView {
    private static Scanner input = null;

    private static StudentBiz studentBiz = null;
    private static TeacherBiz teacherBiz = null;

    public static void main(String[] args) {
        try {
            initialize();
        } catch (SQLException e) {
            System.out.println("软件初始化失败：" + e.getLocalizedMessage());
            System.exit(0);
        }
        System.out.println("软件初始化完成，请选择：");
        // 每个具体的业务方法处理OperationException异常，在main方法中处理SQLException:内部异常，一般是SQL语句出错或DBMS自身错误，一旦出现返回初识界面
        while (true) {
            System.out.println("1.学生注册；2.教师注册；3.学生登录；4.教师登录；5.管理员登录；6.关闭");
            char selection =  Character.toLowerCase(input.nextLine().charAt(0));
            try {
                switch (selection) {
                    case '1':
                        studentRegister();
                        break;
                    case '2':
                        teacherRegister();
                        break;
                    case '3':
                        studentLogin();
                        break;
                    case '4':
                        teacherLogin();
                        break;
                    case '5':
                        administratorLogin();
                        break;
                    case 'q':
                        OperationUtil.exit();
                    default:
                        System.out.println("输入错误，请重新输入！");
                }
            } catch (SQLException | OperationFailureException e) {
                System.out.println("数据库内部操作可能出现错误：" + e.getLocalizedMessage());
            }
        }
    }

    private static void initialize() throws SQLException {
        input = OperationUtil.scannerInstance;
        studentBiz = StudentBiz.getInstance();
        teacherBiz = TeacherBiz.getInstance();
    }

    private static void administratorLogin() throws SQLException, OperationFailureException {
        int errorTimesOfPassword = 0;
        while (true) {
            String id = OperationUtil.inputAndValidateNotEmpty("管理员账号");
            String password = OperationUtil.inputAndValidateNotEmpty("密码");
            if (AdministratorDao.validate(id, password)) {
                // 进入管理员主界面
                System.out.println("开始进入管理员主界面");
                AdministratorView.enterMainView(id);
                break;
            }
            System.out.println("用户名或密码错误");
            // 错误次数达到最大值，系统将退出，否则continue
            OperationUtil.validateErrorTimesOfPassword(++errorTimesOfPassword);
            System.out.println("请重新输入管理员账号和密码");
        }
    }

    private static void teacherLogin() throws SQLException, OperationFailureException {
        int errorTimesOfTpassword = 0;
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            String tpassword = OperationUtil.inputAndValidateNotEmpty("密码");
            teacherBiz.login(tno, tpassword);
            // 进入教师主界面
            System.out.println("开始进入教师主界面");
            TeacherView.enterMainView(tno);
            break;
        }
    }

    private static void studentLogin() throws SQLException, OperationFailureException {
        int errorTimesOfSpassword = 0;
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            String spassword = OperationUtil.inputAndValidateNotEmpty("密码");
            studentBiz.login(sno, spassword);
            // 进入学生主界面
            System.out.println("开始进入教师主界面");
            StudentView.enterMainView(sno);
            break;
        }
    }

    private static void teacherRegister() throws SQLException {
        while (true) {
            // 输入并验证工号
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            // 验证该工号是否已经注册
            if (TeacherDao.getInstance().exist(tno)) {
                System.out.println("该工号已经注册，请重新操作");
                continue;
            }
            // 输入并验证姓名
            String tname = OperationUtil.inputAndValidateNotEmpty("姓名");
            // 输入年龄并验证
            int tage = OperationUtil.inputAndValidateTeacherAge();
            // 输入并验证密码
            String tpassword = OperationUtil.inputAndValidateNotEmpty("密码");
            // 输入并验证重复密码
            OperationUtil.validatePasswordAgain(tpassword);
            teacherBiz.register(new Teacher(tno, tname, tage, tpassword));
            System.out.println("教师注册成功");
            if (!OperationUtil.isContinue("教师注册")) {
                break;
            }
        }
    }

    private static void studentRegister() throws SQLException, OperationFailureException {
        while (true) {
            // 输入并验证学号
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            // 验证该学号是否已经注册
            if (StudentDao.getInstance().exist(sno)) {
                System.out.println("该学号已经注册，请重新操作");
                continue;
            }
            // 输入并验证姓名
            String sname = OperationUtil.inputAndValidateNotEmpty("姓名");
            // 输入性别，性别可以为空
            System.out.println("请输入性别：");
            String ssex = input.nextLine();
            // 输入并验证密码
            String spassword = OperationUtil.inputAndValidateNotEmpty("密码");
            // 输入并验证重复密码
            OperationUtil.validatePasswordAgain(spassword);
            studentBiz.register(new Student(sno, sname, ssex, spassword));
            System.out.println("学生注册成功");
            if (!OperationUtil.isContinue("学生注册")) {
                break;
            }
        }
    }
}
