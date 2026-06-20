package com.wyt.util;

import java.util.Scanner;

/**
 * 操作工具类
 * 提供用户输入处理、菜单显示、数据验证等通用操作方法
 */
public class OperationUtil {
    /** 全局Scanner对象，用于接收用户输入 */
    private static final Scanner SCANNER = new Scanner(System.in);

    /**
     * 私有构造方法，防止实例化
     */
    private OperationUtil() {
    }

    /**
     * 显示主菜单
     */
    public static void showMainMenu() {
        System.out.println("========== 学生成绩管理系统 ==========");
        System.out.println("1. 学生管理");
        System.out.println("2. 课程管理");
        System.out.println("3. 成绩管理");
        System.out.println("4. 退出系统");
        System.out.println("=====================================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 显示学生管理子菜单
     */
    public static void showStudentMenu() {
        System.out.println("========== 学生管理 ==========");
        System.out.println("1. 添加学生");
        System.out.println("2. 删除学生");
        System.out.println("3. 修改学生");
        System.out.println("4. 查询学生");
        System.out.println("5. 返回主菜单");
        System.out.println("==============================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 显示课程管理子菜单
     */
    public static void showCourseMenu() {
        System.out.println("========== 课程管理 ==========");
        System.out.println("1. 添加课程");
        System.out.println("2. 删除课程");
        System.out.println("3. 修改课程");
        System.out.println("4. 查询课程");
        System.out.println("5. 返回主菜单");
        System.out.println("==============================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 显示成绩管理子菜单
     */
    public static void showGradeMenu() {
        System.out.println("========== 成绩管理 ==========");
        System.out.println("1. 添加成绩");
        System.out.println("2. 删除成绩");
        System.out.println("3. 修改成绩");
        System.out.println("4. 查询成绩");
        System.out.println("5. 返回主菜单");
        System.out.println("==============================");
        System.out.print("请输入操作编号：");
    }

    /**
     * 获取用户输入的整数
     * @param prompt 提示信息
     * @return 用户输入的整数
     */
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextInt()) {
            System.out.println("输入无效，请输入整数！");
            SCANNER.next();
            System.out.print(prompt);
        }
        int result = SCANNER.nextInt();
        SCANNER.nextLine();
        return result;
    }

    /**
     * 获取用户输入的字符串
     * @param prompt 提示信息
     * @return 用户输入的字符串
     */
    public static String getStringInput(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    /**
     * 获取用户输入的成绩（0-100之间的整数）
     * @param prompt 提示信息
     * @return 用户输入的成绩
     */
    public static int getScoreInput(String prompt) {
        int score;
        do {
            score = getIntInput(prompt);
            if (score < 0 || score > 100) {
                System.out.println("成绩必须在0-100之间！");
            }
        } while (score < 0 || score > 100);
        return score;
    }

    /**
     * 验证学号格式（6-10位数字）
     * @param sno 学号
     * @return 是否有效
     */
    public static boolean isValidSno(String sno) {
        return sno != null && sno.matches("\\d{6,10}");
    }

    /**
     * 验证课程号格式（以C开头，后跟3位数字）
     * @param cno 课程号
     * @return 是否有效
     */
    public static boolean isValidCno(String cno) {
        return cno != null && cno.matches("^C\\d{3}$");
    }

    /**
     * 验证姓名格式（2-10个汉字）
     * @param name 姓名
     * @return 是否有效
     */
    public static boolean isValidName(String name) {
        return name != null && name.matches("^[\\u4e00-\\u9fa5]{2,10}$");
    }

    /**
     * 验证年龄范围（15-50岁）
     * @param age 年龄
     * @return 是否有效
     */
    public static boolean isValidAge(int age) {
        return age >= 15 && age <= 50;
    }

    /**
     * 验证学分范围（1-10学分）
     * @param credit 学分
     * @return 是否有效
     */
    public static boolean isValidCredit(int credit) {
        return credit >= 1 && credit <= 10;
    }

    /**
     * 询问用户确认操作
     * @param message 确认信息
     * @return 用户是否确认（true表示确认）
     */
    public static boolean confirm(String message) {
        System.out.print(message + " (y/n)：");
        String input = SCANNER.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    /**
     * 等待用户按回车键继续
     */
    public static void pressEnterToContinue() {
        System.out.println("按回车键继续...");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 关闭Scanner资源
     */
    public static void close() {
        SCANNER.close();
    }
}