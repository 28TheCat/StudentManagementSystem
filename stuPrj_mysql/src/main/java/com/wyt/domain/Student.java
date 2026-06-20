package com.wyt.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * 学生实体类
 * 用于表示学生信息
 */
public class Student implements Serializable {
    // 序列化版本号
    private static final long serialVersionUID = 1L;

    /** 学生姓名 */
    private String name;
    /** 学号 */
    private String Sno;
    /** 学生年龄 */
    private int Sage;

    /**
     * 构造方法
     * @param name 学生姓名
     * @param Sno 学号
     * @param Sage 学生年龄
     */
    public Student(String name, String Sno, int Sage) {
        this.name = name;
        this.Sno = Sno;
        this.Sage = Sage;
    }

    /**
     * 获取学生姓名
     * @return 学生姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置学生姓名
     * @param name 学生姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取学号
     * @return 学号
     */
    public String getSno() {
        return Sno;
    }

    /**
     * 设置学号
     * @param sno 学号
     */
    public void setSno(String sno) {
        Sno = sno;
    }

    /**
     * 获取学生年龄
     *
     * @return 学生年龄
     */
    public int getSage() {
        return Sage;
    }

    /**
     * 设置学生年龄
     * @param Sage 学生年龄
     */
    public void setSage(int Sage) {
        this.Sage = Sage;
    }

    /**
     * 判断两个学生对象是否相等
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Student student = (Student) o;
        return Sage == student.Sage && Objects.equals(name, student.name) && Objects.equals(Sno, student.Sno);
    }

    /**
     * 返回学生对象的字符串表示
     * @return 学生信息字符串
     */
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", Sno='" + Sno + '\'' +
                ", Sage=" + Sage +
                '}';
    }
}
