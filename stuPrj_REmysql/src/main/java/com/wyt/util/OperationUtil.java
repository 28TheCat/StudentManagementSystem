package com.wyt.util;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * 操作工具类
 * 提供用户输入处理、菜单显示、数据验证等通用操作方法
 */
public class OperationUtil {
    // 输入的字符串为空不能达到的次数，否则程序强行退出
    private static final int MAX_EMPTY = Integer.parseInt(PropertiesUtil.getProperty("maxEmptyTimes"));
    // 输入或验证密码不能达到的次数，否则程序强行退出
    private static final int MAX_PASSWORD = Integer.parseInt(PropertiesUtil.getProperty("maxPasswordTimes"));
    // 获得教师的默认年龄
    private static final int DEFAULT_TEACHER_AGE = Integer.parseInt(PropertiesUtil.getProperty("defaultTeacherAge"));
    // 获得课程默认学分
    private static final int DEFAULT_CCREDIT = Integer.parseInt(PropertiesUtil.getProperty("defaultCredit"));
    // 获得课程学分最高值
    private static final int MAX_CREDIT = Integer.parseInt(PropertiesUtil.getProperty("maxCredit"));
    // 获得课程默认分数
    private static final int DEFAULT_SCORE = Integer.parseInt(PropertiesUtil.getProperty("defaultScore"));
    // 获得课程默认最高分
    private static final int MAX_SCORE = Integer.parseInt(PropertiesUtil.getProperty("maxScore"));

    // 定义全局Scanner实例scannerInstance，否则可能导致console混乱
    public static Scanner scannerInstance = new Scanner(System.in);
    //是否继续操作
    public static boolean isContinue(String operation) {
        System.out.println("是否继续" + operation + "?(y/n)");
        return validateInputY();
    }
    //验证用户输入的是不是以'y'开头
    public static boolean validateInputY() {
        char c = Character.toLowerCase(scannerInstance.nextLine().charAt(0));
        return c == 'y';
    }
    //级联发生（危险操作）时将向用户提醒，验证用户输入的是y
    public static boolean validateDanger(String operation) {
        System.out.println(operation + "(y/n)");
        return validateInputY();
    }
    //输入信息并确保不能为空，返回用户输入的信息
    public static String inputAndValidateNotEmpty(String description) {
        int errorTimes = 0;
        while (true) {
            System.out.println("请输入" + description + "：");
            String content = scannerInstance.nextLine();
            if (content == null || content.equals("")) {
                System.out.println(description + "不能为空，请重新输入");
                if (++errorTimes >= MAX_EMPTY) {
                    System.out.println("达到最大" + MAX_EMPTY + "次非空错误，程序退出");
                    exit();
                }
                continue;
            }
            // 一旦非空输入content，则返回
            return content;
        }
    }
    //验证密码(输入)错误的次数
    public static boolean validateErrorTimesOfPassword(int errorTimes) {
        if (errorTimes >= MAX_PASSWORD) {
            System.out.println("达到最大" + MAX_PASSWORD + "次密码错误，程序退出");
            exit();
        }
        return true;
    }
    // 退出系统，先关闭scanner
    public static void exit() {
        scannerInstance.close();
        System.exit(0);
    }
    //输入并验证教师的年龄，返回年龄
    public static int inputAndValidateTeacherAge() {
        int tage = 0;
        System.out.println("请输入年龄：");
        try {
            tage = scannerInstance.nextInt();// 这里如果输入的不是int，会出现InputMismatchException
            if (tage < 0 || tage > 100) {
                System.out.println("输入的年龄必须在[0, 100]，否则使用教师年龄默认值" + DEFAULT_TEACHER_AGE);
                tage = DEFAULT_TEACHER_AGE;
            }
        } catch (InputMismatchException e) {
            System.out.println("输入的年龄为非法字符，将使用教师年龄默认值" + DEFAULT_TEACHER_AGE);
            tage = DEFAULT_TEACHER_AGE;
        }
        scannerInstance.nextLine();// 注意：让扫描器换行
        return tage;
    }
    //输入并验证课程学分，返回学分
    public static int inputAndValidateCcredit() {
        int ccredit = 0;
        System.out.println("请输入学分：");
        try {
            ccredit = scannerInstance.nextInt();// 这里如果输入的不是int，会出现InputMismatchException
            if (ccredit < 0 || ccredit > MAX_CREDIT) {
                System.out.println("输入的年龄必须在[0, " + MAX_CREDIT + "]，否则使用学分默认值" + DEFAULT_CCREDIT);
                ccredit = DEFAULT_CCREDIT;
            }
        } catch (InputMismatchException e) {
            System.out.println("输入的学分为非法字符，将使用学分默认值" + DEFAULT_CCREDIT);
            ccredit = DEFAULT_CCREDIT;
        }
        scannerInstance.nextLine();// 注意：让扫描器换行
        return ccredit;
    }
    //输入并验证分数，返回分数
    public static int inputAndValidateScore() {
        int score = 0;
        System.out.println("请输入分数：");
        try {
            score = scannerInstance.nextInt();// 这里如果输入的不是int，会出现InputMismatchException
            if (score < 0 || score > MAX_SCORE) {
                System.out.println("输入的分数必须在[0, " + MAX_SCORE + "]，否则使用分数默认值" + DEFAULT_SCORE);
                score = DEFAULT_SCORE;
            }
        } catch (InputMismatchException e) {
            System.out.println("输入的分数为非法字符，将使用分数默认值" + DEFAULT_SCORE);
            score = DEFAULT_SCORE;
        }
        scannerInstance.nextLine();// 注意：让扫描器换行
        return score;
    }
    //验证重复密码是否和密码一致
    public static boolean validatePasswordAgain(String password) {
        // 输入并验证重复密码
        int errorTimes = 0;
        while (true) {
            System.out.println("请再次输入密码：");
            String passwordAgain = scannerInstance.nextLine();
            if (!password.equals(passwordAgain)) {
                System.out.println("重复密码和密码不一致，请重新操作");
                if (++errorTimes >= MAX_PASSWORD) {
                    System.out.println("达到最大" + MAX_PASSWORD + "次重复密码错误，程序退出");
                    exit();
                }
                continue;
            }
            return true;
        }
    }
}
