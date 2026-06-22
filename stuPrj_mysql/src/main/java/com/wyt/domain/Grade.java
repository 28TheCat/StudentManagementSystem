package com.wyt.domain;

import java.io.Serializable;

/**
 * 成绩实体类
 * 用于表示学生选课成绩信息
 */
public class Grade implements Serializable {
    /** 序列化版本号 */
    private static final long serialVersionUID = 1L;

    /** 学号（关联 Student.sno） */
    private String sno;
    /** 课程号（关联 Course.cno） */
    private String cno;
    /** 成绩 */
    private int score;

    /**
     * 构造方法
     * @param sno 学号
     * @param cno 课程号
     * @param score 成绩
     */
    public Grade(String sno, String cno, int score) {
        this.sno = sno;
        this.cno = cno;
        this.score = score;
    }

    /**
     * 获取学号
     *
     * @return 学号
     */
    public String getSno() {
        return sno;
    }

    /**
     * 设置学号
     * @param sno 学号
     */
    public void setSno(String sno) {
        this.sno = sno;
    }

    /**
     * 获取课程号
     * @return 课程号
     */
    public String getCno() {
        return cno;
    }

    /**
     * 设置课程号
     * @param cno 课程号
     */
    public void setCno(String cno) {
        this.cno = cno;
    }

    /**
     * 获取成绩
     *
     * @return 成绩
     */
    public int getScore() {
        return score;
    }

    /**
     * 设置成绩
     * @param score 成绩
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * 返回成绩对象的字符串表示
     * @return 成绩信息字符串
     */
    @Override
    public String toString() {
        return "Grade{" +
                "sno='" + sno + '\'' +
                ", cno='" + cno + '\'' +
                ", score=" + score +
                '}';
    }
}
