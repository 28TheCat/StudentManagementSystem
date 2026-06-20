package com.wyt.util;

import java.util.List;

/**
 * 显示工具类
 * 提供数据展示的通用方法
 */
public class DisPlayUtil {

    /**
     * 私有构造方法，防止实例化
     */
    private DisPlayUtil() {
    }

    /**
     * 显示操作结果统计信息
     * @param results 结果数组，results[0]为主表影响记录数，results[1]为级联表影响记录数
     * @param operation 操作类型（如"添加"、"删除"、"修改"）
     * @param tableName 表名
     */
    public static void display(int[] results, String operation, String tableName) {
        System.out.println("已" + operation + "了" + tableName + "中的" + results[0] + "条记录");
        if (results[1] > 0) {
            System.out.println("同时级联" + operation + "了成绩表中的" + results[1] + "条记录");
        }
    }

    /**
     * 显示对象列表
     * 如果列表为空，显示提示信息
     * @param objects 对象列表
     */
    public static void display(List<?> objects) {
        if (objects == null || objects.isEmpty()) {
            System.out.println("暂无数据");
            return;
        }
        for (Object object : objects) {
            System.out.println(object);
        }
    }

    /**
     * 显示单个对象
     * 如果对象为null，显示提示信息
     * @param object 对象
     */
    public static void display(Object object) {
        if (object == null) {
            System.out.println("暂无数据");
        } else {
            System.out.println(object.toString());
        }
    }
}