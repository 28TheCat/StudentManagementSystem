package com.wyt.view;

import com.wyt.exception.MyException;
import com.wyt.util.OperationUtil;

import java.io.IOException;
import java.sql.SQLException;

/**
 * 主视图类
 * 作为学生成绩管理系统的主入口，提供系统主菜单和功能导航
 * 用户通过主菜单选择进入不同的功能模块：学生管理、课程管理、成绩管理
 */
public class MainView {

    /**
     * 程序主入口方法
     * 启动系统主菜单循环，处理用户选择并导航到对应功能模块
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {

        while (true) {
            OperationUtil.showMainMenu();
            int choice = OperationUtil.getIntInput("");

            try {
                switch (choice) {
                    case 1:
                        StudentView.enterStudentView();
                        break;
                    case 2:
                        CourseView.enterCourseView();
                        break;
                    case 3:
                        GradeView.enterGradeView();
                        break;
                    case 4:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("❌ 输入错误，请输入数字 1-4！");
                        OperationUtil.pressEnterToContinue();
                }
            } catch (MyException | IOException | SQLException e) {
                System.out.println("❌ 系统异常：" + e.getMessage());
                OperationUtil.pressEnterToContinue();
            }
        }
    }
}