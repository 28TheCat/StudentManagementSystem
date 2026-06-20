package com.wyt.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * 课程实体类
 * 用于表示课程信息
 */
public class Course implements Serializable {
    // 序列化版本号
    private static final long serialVersionUID = 1L;

    /** 课程号 */
    private String Cno;
    /** 课程名称 */
    private String Cname;
    /** 课程学分 */
    private int Ccredit;

    /**
     * 构造方法
     * @param cno 课程号
     * @param cname 课程名称
     * @param ccredit 课程学分
     */
    public Course(String cno, String cname, int ccredit) {
        Cno = cno;
        Cname = cname;
        Ccredit = ccredit;
    }

    /**
     * 获取课程号
     * @return 课程号
     */
    public String getCno() {
        return Cno;
    }

    /**
     * 设置课程号
     * @param cno 课程号
     */
    public void setCno(String cno) {
        Cno = cno;
    }

    /**
     * 获取课程名称
     * @return 课程名称
     */
    public String getCname() {
        return Cname;
    }

    /**
     * 设置课程名称
     * @param cname 课程名称
     */
    public void setCname(String cname) {
        Cname = cname;
    }

    /**
     * 获取课程学分
     *
     * @return 课程学分
     */
    public String getCcredit() {
        return Ccredit;
    }

    /**
     * 设置课程学分
     * @param ccredit 课程学分
     */
    public void setCcredit(int ccredit) {
        Ccredit = ccredit;
    }

    /**
     * 判断两个课程对象是否相等
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Course course = (Course) o;
        return Ccredit == course.Ccredit && Objects.equals(Cno, course.Cno) && Objects.equals(Cname, course.Cname);
    }

    /**
     * 返回课程对象的字符串表示
     * @return 课程信息字符串
     */
    @Override
    public String toString() {
        return "Course{" +
                "Cno='" + Cno + '\'' +
                ", Cname='" + Cname + '\'' +
                ", Ccredit=" + Ccredit +
                '}';
    }
}
