package storage;

import model.Course;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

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

public class FileManager {

    private static final String FILE_NAME = "courses.txt";

    public static void saveCourses(ArrayList<Course> courses) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Course course : courses) {

                writer.write(
                        course.getCourseCode() + "," +
                                course.getCourseTitle() + "," +
                                course.getUnit());

                writer.newLine();

            }

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss");

            System.out.println("\n========================================");
            System.out.println("✓ Courses saved successfully.");
            System.out.println("Saved on: " +
                    LocalDateTime.now().format(formatter));
            System.out.println("========================================");

        } catch (IOException e) {

            System.out.println("\nUnable to save courses.");
            System.out.println("Reason: " + e.getMessage());

        }

    }

    public static ArrayList<Course> loadCourses() {

        ArrayList<Course> courses = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("\nNo saved course file found.");

            return courses;

        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    String code = data[0];
                    String title = data[1];
                    int unit = Integer.parseInt(data[2]);

                    courses.add(new Course(code, title, unit));

                }

            }

            System.out.println("\n========================================");
            System.out.println("✓ Courses loaded successfully.");
            System.out.println("Total Courses Loaded: " + courses.size());
            System.out.println("========================================");

        } catch (IOException e) {

            System.out.println("Error reading file.");
            System.out.println(e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Invalid data found in file.");

        }

        return courses;

    }

}