package app;

import service.CourseManager;
import storage.FileManager;

import java.util.InputMismatchException;
import java.util.Scanner;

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

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CourseManager manager = new CourseManager();

        boolean running = true;

        while (running) {

            System.out.println("\n========================================================");
            System.out.println("      STUDENT COURSE MANAGEMENT SYSTEM");
            System.out.println("========================================================");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Compute Total Units");
            System.out.println("7. Count Total Courses");
            System.out.println("8. Save Courses");
            System.out.println("9. Load Courses");
            System.out.println("10. Exit");
            System.out.println("========================================================");

            System.out.print("Choose an option: ");

            try {

                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Course Code: ");
                        String code = input.nextLine();

                        System.out.print("Course Title: ");
                        String title = input.nextLine();

                        System.out.print("Course Unit: ");
                        int unit = input.nextInt();
                        input.nextLine();

                        manager.addCourse(code, title, unit);
                        break;

                    case 2:

                        manager.displayCourses();
                        break;

                    case 3:

                        System.out.print("Enter Course Code: ");
                        manager.searchCourse(input.nextLine());
                        break;

                    case 4:

                        System.out.print("Course Code: ");
                        String updateCode = input.nextLine();

                        System.out.print("New Title: ");
                        String newTitle = input.nextLine();

                        System.out.print("New Unit: ");
                        int newUnit = input.nextInt();
                        input.nextLine();

                        manager.updateCourse(updateCode, newTitle, newUnit);
                        break;

                    case 5:

                        System.out.print("Course Code to Delete: ");
                        manager.deleteCourse(input.nextLine());
                        break;

                    case 6:

                        System.out.println("\nTotal Units = " +
                                manager.computeTotalUnits());
                        break;

                    case 7:

                        System.out.println("\nTotal Courses = " +
                                manager.countCourses());
                        break;

                    case 8:

                        FileManager.saveCourses(manager.getCourses());
                        break;

                    case 9:

                        manager.setCourses(FileManager.loadCourses());
                        break;

                    case 10:

                        System.out.print("\nAre you sure you want to exit? (Y/N): ");

                        String answer = input.nextLine();

                        if (answer.equalsIgnoreCase("Y")) {

                            running = false;

                            System.out.println("\nThank you for using the Student Course Management System.");

                        }

                        break;

                    default:

                        System.out.println("\nInvalid menu option.");

                }

            } catch (InputMismatchException e) {

                System.out.println("\nInvalid input. Please enter numbers only.");
                input.nextLine();

            }

        }

        input.close();

    }

}