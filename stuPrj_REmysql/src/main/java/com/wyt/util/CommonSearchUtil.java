package com.wyt.util;

import com.wyt.biz.CourseBiz;
import com.wyt.biz.GradeBiz;
import com.wyt.biz.StudentBiz;
import com.wyt.biz.TeacherBiz;
import com.wyt.domain.Course;
import com.wyt.domain.Grade;
import com.wyt.domain.Student;
import com.wyt.domain.Teacher;
import com.wyt.exception.OperationFailureException;

import java.sql.SQLException;
import java.util.List;

/**
 * 通用搜索工具类
 * 提供通用的搜索和查询功能
 */
public class CommonSearchUtil {
    public static final String NO_RECORD = "没有符合条件的记录";

    private static StudentBiz studentBiz = null;
    private static CourseBiz courseBiz = null;
    private static TeacherBiz teacherBiz = null;
    private static GradeBiz gradeBiz = null;
    // 静态成员变量的初始化
    static {
        try {
            studentBiz = StudentBiz.getInstance();
            courseBiz = CourseBiz.getInstance();
            teacherBiz = TeacherBiz.getInstance();
            gradeBiz = GradeBiz.getInstance();
        } catch (SQLException e) {
            System.out.println("数据库内部错误：" + e.getLocalizedMessage());
        }
    }

    // 查询所有选了课的学生
    public static void searchAllStudentsOfSelectedCourse() throws SQLException {
        List<Student> studentList = studentBiz.queryAllStudentsOfSelectedCourse();
        if (studentList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(studentList, "选课学生");
        }
        System.out.println();
    }

    // 查询指定学号的选了课的学生
    public static void searchStudentOfSelectedCourse() throws SQLException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            Student student = studentBiz.queryStudentOfSelectedCourseBySno(sno);
            if (student == null) {
                System.out.println(NO_RECORD);
            } else {
                // 输出该生详细信息
                System.out.println(student);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定学号的选了课的学生")) {
                break;
            }
        }
    }

    // 查询所有的学生
    public static void searchAllStudents() throws SQLException, OperationFailureException {
        List<Student> studentList = studentBiz.queryAllStudents();
        if (studentList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(studentList, "所有学生");
        }
        System.out.println();
    }

    // 查询指定学号的学生
    public static void searchStudent() throws SQLException, OperationFailureException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            Student student = studentBiz.queryStudentBySno(sno);
            if (student == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(student);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定学号的学生")) {
                break;
            }
        }
    }

    // 查询所有开课课程
    public static void searchAllOpenedCourses() throws SQLException, OperationFailureException {
        List<Course> courseList = courseBiz.queryAllOpenCourses();
        if (courseList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(courseList, "开课课程");
        }
        System.out.println();
    }

    // 查询指定课程号的开课课程
    public static void searchOpenedCourse() throws SQLException {
        while (true) {
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            Course course = courseBiz.queryOpenCourse(cno);
            if (course == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(course);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定课程号的开课课程")) {
                break;
            }
        }
    }

    // 查询所有课程信息
    public static void searchAllCourses() throws SQLException {
        List<Course> courseList = courseBiz.queryAllCourses();
        if (courseList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(courseList, "所有课程");
        }
        System.out.println();
    }

    // 查询指定课程号课程
    public static void searchCourse() throws SQLException {
        while (true) {
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            Course course = courseBiz.queryCourse(cno);
            if (course == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(course);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定课程号课程")) {
                break;
            }
        }
    }

    // 查询指定学号和课程号的成绩
    public static void searchGradeBySnoTnoCno() throws SQLException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            Grade grade = gradeBiz.queryGradeBySnoTnoCno(sno, tno, cno);
            if (grade == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(grade);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定学号和课程号的成绩")) {
                break;
            }
        }
    }

    // 查询指定学号学生的成绩单
    public static void searchAllGradesBySno() throws SQLException, OperationFailureException {
        while (true) {
            String sno = OperationUtil.inputAndValidateNotEmpty("学号");
            List<Grade> gradeList = gradeBiz.queryAllGradesBySno(sno);
            if (gradeList.isEmpty()) {
                System.out.println(NO_RECORD);
            } else {
                DisplayUtil.displayList(gradeList, sno + "成绩");
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定学号学生的成绩单")) {
                break;
            }
        }
    }

    // 查询指定课程号的成绩单
    public static void searchAllGradesByCno() throws SQLException, OperationFailureException {
        while (true) {
            String cno = OperationUtil.inputAndValidateNotEmpty("课程号");
            List<Grade> gradeList = gradeBiz.queryAllGradesByCno(cno);
            if (gradeList.isEmpty()) {
                System.out.println(NO_RECORD);
            } else {
                DisplayUtil.displayList(gradeList, cno + "成绩");
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定课程号的成绩单")) {
                break;
            }
        }
    }

    // 查询所有开课教师
    public static void searchAllOpenedTeachers() throws SQLException {
        List<Teacher> teacherList = teacherBiz.queryAllOpenTeachers();
        if (teacherList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(teacherList, "开课教师");
        }
        System.out.println();
    }

    // 查询指定工号的开课教师
    public static void searchOpenedTeacher() throws SQLException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            Teacher teacher = teacherBiz.queryOpenTeacher(tno);
            if (teacher == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(teacher);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定工号的开课教师")) {
                break;
            }
        }
    }

    // 查询所有教师
    public static void searchAllTeachers() throws SQLException {
        List<Teacher> teacherList = teacherBiz.queryAllTeachers();
        if (teacherList.isEmpty()) {
            System.out.println(NO_RECORD);
        } else {
            DisplayUtil.displayList(teacherList, "所有教师");
        }
        System.out.println();
    }

    // 查询指定工号教师
    public static void searchTeacher() throws SQLException {
        while (true) {
            String tno = OperationUtil.inputAndValidateNotEmpty("工号");
            Teacher teacher = teacherBiz.queryTeacher(tno);
            if (teacher == null) {
                System.out.println(NO_RECORD);
            } else {
                System.out.println(teacher);
            }
            System.out.println();
            if (!OperationUtil.isContinue("查询指定工号的开课教师")) {
                break;
            }
        }
    }

}
