package com.wyt.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * 成绩实体类
 * 用于表示学生课程成绩信息，封装学号、课程号和成绩等数据
 */
public class Grade implements Serializable {
    private Student student;
    private Teacher teacher;
    private Course course;
    private int score;

    /**
     * 无参构造方法
     */
    public Grade() {
    }

    /**
     * 全参构造方法
     *
     * @param student 学生对象
     * @param teacher 教师对象
     * @param course  课程对象
     * @param score   成绩
     */
    public Grade(Student student, Teacher teacher, Course course, int score) {
        this.student = student;
        this.teacher = teacher;
        this.course = course;
        this.score = score;
    }

    /**
     * 简单构造方法（用于数据库查询）
     *
     * @param sno   学号
     * @param cno   课程号
     * @param score 成绩
     */
    public Grade(String sno, String cno, int score) {
        this.student = new Student();
        this.student.setSno(sno);
        this.course = new Course();
        this.course.setCno(cno);
        this.score = score;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public String getSno() {
        return student != null ? student.getSno() : null;
    }

    public String getCno() {
        return course != null ? course.getCno() : null;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Grade grade = (Grade) o;
        return score == grade.score && Objects.equals(student, grade.student) && Objects.equals(teacher, grade.teacher) && Objects.equals(course, grade.course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, teacher, course, score);
    }

    @Override
    public String toString() {
        return "Grade{" +
                "student=" + student +
                ", teacher=" + teacher +
                ", course=" + course +
                ", score=" + score +
                '}';
    }
}
