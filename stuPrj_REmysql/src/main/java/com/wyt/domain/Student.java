package com.wyt.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * 学生实体类
 * 用于表示学生信息
 */
public class Student implements Serializable {


    /**
     * 学生姓名
     */
    private String name;
    /**
     * 学号
     */
    private String Sno;
    /**
     * 学生性别
     */
    private String Ssex;
    /**
     * 学生密码
     */
    private String Spassword;

    /**
     * 无参构造方法
     */
    public Student() {
    }


    /**
     * 构造方法（包含密码和性别）
     *
     * @param name      学生姓名
     * @param Sno       学号
     * @param Ssex      学生性别
     * @param Spassword 学生密码
     */
    public Student(String name, String Sno, String Ssex, String Spassword) {
        this.name = name;
        this.Sno = Sno;
        this.Ssex = Ssex;
        this.Spassword = Spassword;
    }

    public Student(String currentSno, String sname, String ssex) {
    }

    /**
     * 获取学生姓名
     *
     * @return 学生姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置学生姓名
     *
     * @param name 学生姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取学号
     *
     * @return 学号
     */
    public String getSno() {
        return Sno;
    }

    /**
     * 设置学号
     *
     * @param sno 学号
     */
    public void setSno(String sno) {
        Sno = sno;
    }


    /**
     * 获取学生性别
     *
     * @return 学生性别
     */
    public String getSsex() {
        return Ssex;
    }

    /**
     * 设置学生性别
     *
     * @param Ssex 学生性别
     */
    public void setSsex(String Ssex) {
        this.Ssex = Ssex;
    }

    /**
     * 获取学生密码
     *
     * @return 学生密码
     */
    public String getSpassword() {
        return Spassword;
    }

    /**
     * 设置学生密码
     *
     * @param Spassword 学生密码
     */
    public void setSpassword(String Spassword) {
        this.Spassword = Spassword;
    }

    public String getSnoSname() {
        return Sno + " " + name;
    }

    /**
     * 判断两个学生对象是否相等
     *
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Student student = (Student) o;
        return Objects.equals(name, student.name) && Objects.equals(Sno, student.Sno);
    }

    /**
     * 返回学生对象的字符串表示
     *
     * @return 学生信息字符串
     */
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", Sno='" + Sno + '\'' +
                ", Ssex='" + Ssex + '\'' +
                ", Spassword='" + Spassword + '\'' +
                '}';
    }
}
