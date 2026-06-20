package com.wyt.exception;

/**
 * 自定义异常类
 * 用于处理业务逻辑中的异常情况
 */
public class MyException extends Exception {
    // 序列化版本号
    private static final long serialVersionUID = 1L;

    /**
     * 构造方法
     * @param description 异常描述信息
     */
    public MyException(String description) {
        super(description);
    }
}