package com.ncs;

import com.ncs.entity.Course;
import com.ncs.entity.Student;
import com.ncs.exception.EntityNotFoundException;
import com.ncs.repository.CourseRepository;
import com.ncs.repository.EnrollmentRepository;
import com.ncs.repository.StudentRepository;
import com.ncs.service.CourseService;
import com.ncs.service.EnrollmentService;
import com.ncs.service.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Sabse pehle Repositories initialize karo (Data Storage)
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        // 2. Phir Services initialize karo aur unko unka Repository de do (Business Logic)
        StudentService studentService = new StudentService(studentRepo);
        CourseService courseService = new CourseService(courseRepo);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepo);

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("  Welcome to Student Management System!  ");
        System.out.println("=========================================");

        // 3. Main System Loop
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add a New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Add a New Course");
            System.out.println("4. View All Courses");
            System.out.println("5. Enroll Student in a Course");
            System.out.println("6. Exit");
            System.out.print("Select an option (1-6): ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Buffer clear karne ke liye
            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
                scanner.nextLine(); // Clear the bad input
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter First Name: ");
                        String fName = scanner.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lName = scanner.nextLine();
                        System.out.print("Enter Batch: ");
                        String batch = scanner.nextLine();

                        studentService.addStudent(fName, lName, batch);
                        break;

                    case 2:
                        System.out.println("\n--- Student List ---");
                        for (Student s : studentService.getAllStudents()) {
                            System.out.println("ID: " + s.getId() + " | Name: " + s.getFirstName() + " " + s.getLastName() + " | Batch: " + s.getBatch() + " | Active: " + s.isActive());
                        }
                        break;

                    case 3:
                        System.out.print("Enter Course Name: ");
                        String cName = scanner.nextLine();
                        System.out.print("Enter Description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Enter Duration (in weeks): ");
                        int duration = scanner.nextInt();
                        scanner.nextLine();

                        courseService.addCourse(cName, desc, duration);
                        break;

                    case 4:
                        System.out.println("\n--- Course List ---");
                        for (Course c : courseService.getAllCourses()) {
                            System.out.println("ID: " + c.getId() + " | Name: " + c.getCourseName() + " | Duration: " + c.getDurationInWeeks() + " weeks");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int sId = scanner.nextInt();
                        System.out.print("Enter Course ID: ");
                        int cId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Enrollment Date (DD-MM-YYYY): ");
                        String date = scanner.nextLine();

                        // Verification check: Dekho ki student aur course exist karte hain ya nahi
                        studentService.getStudentById(sId); // Throws exception if not found
                        courseService.getCourseById(cId);   // Throws exception if not found

                        enrollmentService.enrollStudent(sId, cId, date);
                        break;

                    case 6:
                        running = false;
                        System.out.println("Exiting the system. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (EntityNotFoundException e) {
                // Agar ID galat daali ho toh ye error dikhega system crash hone ke bajaye
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}