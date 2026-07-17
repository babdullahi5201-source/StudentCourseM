package service;

import model.Course;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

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

public class CourseManager {

    // Stores all the courses
    private ArrayList<Course> courses = new ArrayList<>();


    public void addCourse(String code, String title, int unit) {

        code = code.trim().toUpperCase();
        title = title.trim();

        if (code.isEmpty()) {
            System.out.println("❌ Course code cannot be empty.");
            return;
        }

        if (title.isEmpty()) {
            System.out.println("❌ Course title cannot be empty.");
            return;
        }

        if (unit <= 0) {
            System.out.println("❌ Unit must be greater than zero.");
            return;
        }

        // Check duplicate course
        for (Course c : courses) {

            if (c.getCourseCode().equalsIgnoreCase(code)) {

                System.out.println("❌ Course already exists.");
                return;

            }

        }

        courses.add(new Course(code, title, unit));

        System.out.println("✅ Course added successfully.");

    }


    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("\nNo courses available.");
            return;
        }

        sortCourses();

        System.out.println("\n==================================================================");
        System.out.printf("%-15s %-35s %-5s%n",
                "Course Code",
                "Course Title",
                "Unit");
        System.out.println("==================================================================");

        for (Course course : courses) {
            System.out.println(course);
        }

        System.out.println("==================================================================");
    }


    public void searchCourse(String code) {

        code = code.trim().toUpperCase();

        Course result = recursiveSearch(code, 0);

        if (result == null) {

            System.out.println("\nCourse not found.");

        } else {

            System.out.println("\n===========================");
            System.out.println("COURSE FOUND");
            System.out.println("===========================");
            System.out.println("Course Code : " + result.getCourseCode());
            System.out.println("Course Title: " + result.getCourseTitle());
            System.out.println("Course Unit : " + result.getUnit());
            System.out.println("===========================");

        }

    }


    private Course recursiveSearch(String code, int index) {

        if (index >= courses.size()) {
            return null;
        }

        if (courses.get(index).getCourseCode().equalsIgnoreCase(code)) {
            return courses.get(index);
        }

        return recursiveSearch(code, index + 1);

    }


    public int computeTotalUnits() {

        int total = 0;

        for (Course course : courses) {

            total += course.getUnit();

        }

        return total;

    }


    public void sortCourses() {

        Collections.sort(courses,
                Comparator.comparing(Course::getCourseCode));

    }


    public void deleteCourse(String code) {

        code = code.trim().toUpperCase();

        for (Course course : courses) {

            if (course.getCourseCode().equalsIgnoreCase(code)) {

                courses.remove(course);

                System.out.println("✅ Course deleted successfully.");

                return;

            }

        }

        System.out.println("❌ Course not found.");

    }


    public void updateCourse(String code,
                             String newTitle,
                             int newUnit) {

        code = code.trim().toUpperCase();

        for (Course course : courses) {

            if (course.getCourseCode().equalsIgnoreCase(code)) {

                course.setCourseTitle(newTitle.trim());

                course.setUnit(newUnit);

                System.out.println("✅ Course updated successfully.");

                return;

            }

        }

        System.out.println("❌ Course not found.");

    }


    public int countCourses() {

        return recursiveCount(0);

    }

    private int recursiveCount(int index) {

        if (index >= courses.size()) {
            return 0;
        }

        return 1 + recursiveCount(index + 1);

    }


    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void setCourses(ArrayList<Course> courses) {
        this.courses = courses;
    }

}