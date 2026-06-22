package com.wyt.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * 教师实体类
 * 用于表示教师信息，封装教师的工号、姓名、年龄和密码等数据
 */
public class Teacher implements Serializable {
    /**
     * 序列化版本号
     */
    private static final long serialVersionUID = 1L;

    /**
     * 教师工号
     */
    private String tno;
    /**
     * 教师姓名
     */
    private String tname;
    /**
     * 教师年龄
     */
    private int tage;
    /**
     * 教师密码
     */
    private String tpassword;

    /**
     * 无参构造方法
     */
    public Teacher() {
    }

    /**
     * 全参构造方法
     *
     * @param tno       教师工号
     * @param tname     教师姓名
     * @param tage      教师年龄
     * @param tpassword 教师密码
     */
    public Teacher(String tno, String tname, int tage, String tpassword) {
        this.tno = tno;
        this.tname = tname;
        this.tage = tage;
        this.tpassword = tpassword;
    }

    public Teacher(String currentTno, String tname, int tage) {
    }

    /**
     * 获取教师工号
     *
     * @return 教师工号
     */
    public String getTno() {
        return tno;
    }

    /**
     * 设置教师工号
     *
     * @param tno 教师工号
     */
    public void setTno(String tno) {
        this.tno = tno;
    }

    /**
     * 获取教师姓名
     *
     * @return 教师姓名
     */
    public String getTname() {
        return tname;
    }

    /**
     * 设置教师姓名
     *
     * @param tname 教师姓名
     */
    public void setTname(String tname) {
        this.tname = tname;
    }

    /**
     * 获取教师年龄
     *
     * @return 教师年龄
     */
    public int getTage() {
        return tage;
    }

    /**
     * 设置教师年龄
     *
     * @param tage 教师年龄
     */
    public void setTage(int tage) {
        this.tage = tage;
    }

    /**
     * 获取教师密码
     *
     * @return 教师密码
     */
    public String getTpassword() {
        return tpassword;
    }

    /**
     * 设置教师密码
     *
     * @param tpassword 教师密码
     */
    public void setTpassword(String tpassword) {
        this.tpassword = tpassword;
    }

    /**
     * 判断两个教师对象是否相等
     *
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Teacher teacher = (Teacher) o;
        return tage == teacher.tage && Objects.equals(tno, teacher.tno) && Objects.equals(tname, teacher.tname) && Objects.equals(tpassword, teacher.tpassword);
    }

    /**
     * 返回教师对象的哈希码
     *
     * @return 哈希码
     */
    @Override
    public int hashCode() {
        return Objects.hash(tno, tname, tage, tpassword);
    }

    /**
     * 返回教师对象的字符串表示
     *
     * @return 教师信息字符串
     */
    @Override
    public String toString() {
        return "Teacher{" +
                "tno='" + tno + '\'' +
                ", tname='" + tname + '\'' +
                ", tage=" + tage +
                '}';
    }
}
