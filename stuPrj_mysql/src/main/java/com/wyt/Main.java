package com.wyt;

/**
 * 项目示例入口类
 * 这是一个简单的示例入口，用于测试项目环境是否正常
 * 实际项目入口为 MainView.java
 */
public class Main {

    /**
     * 示例主方法
     * 输出欢迎信息并演示基本循环
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}