package com.wyt.util;

import java.util.List;

/**
 * 显示工具类
 * 提供数据展示的通用方法，包括列表、对象、操作结果等的格式化输出
 */
public class DisplayUtil {
    public static void displayList(List<?> list, String description) {
        System.out.println("------------------" + description + "�б�------------------");
        for (Object object : list) {
            System.out.println(object);
        }
        System.out.println("-------------------end--------------------");
    }
}
