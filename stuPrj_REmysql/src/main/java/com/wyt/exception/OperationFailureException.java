package com.wyt.exception;

/**
 * 操作失败异常类
 * 用于表示业务操作失败时的异常情况
 */
public class OperationFailureException extends Exception {
    /** 序列化版本号 */
    private static final long serialVersionUID = 1L;

    /**
     * 构造方法
     * @param msg 异常描述信息
     */
    public OperationFailureException(String msg) {
        super(msg);
    }
}
