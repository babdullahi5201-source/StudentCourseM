package model;

/*
 * Student Course Management System
 * COS201 Programming I
 * Mid-Semester Lab Assessment
 *
 * Student Name: ABDULLAHI BILYAMINU ITOPA
 * Matric Number: 2025/A/SENG/0284
 *
 * MIVA Open University
 */

public class Course {
    private String courseCode;
    private String courseTitle;
    private int unit;

    public Course(String courseCode, String courseTitle, int unit) {

        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.unit = unit;

    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getUnit() {
        return unit;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseCode='" + courseCode + '\'' +
                ", courseTitle='" + courseTitle + '\'' +
                ", unit=" + unit +
                '}';
    }
}