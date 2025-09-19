package main;

import java.util.Scanner;

// Import from features package
import features.UserManagement;
import features.CourseManagement;
import features.EnrollmentManagement;

// Import from models package
import models.User;
import models.CourseModel;
import models.LoginModel;

// Import from util package
import util.Utils;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManagement userManagement = new UserManagement();
        CourseManagement courseManagement = new CourseManagement();
        EnrollmentManagement enrollment = new EnrollmentManagement(userManagement, courseManagement);

        // Default admin
        User admin = new User(1, "Admin", "admin@mail.com", "0000000000", "admin123", "admin");
        userManagement.addUser(admin);

        boolean running = true;
        while (running) {
            System.out.println("\n===== STUDENT-COURSE SYSTEM =====");
            System.out.println("1. Register (Student)");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String semail = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String sphone = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String spass = sc.nextLine();
                    enrollment.register(new User(sid, sname, semail, sphone, spass, "student"));
                    break;

                case 2:
                    System.out.print("Enter Email: ");
                    String lemail = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String lpass = sc.nextLine();
                    User loggedIn = enrollment.login(new LoginModel(lemail, lpass));

                    if (loggedIn != null) {
                        if (loggedIn.getUserType().equals("admin")) {
                            adminMenu(sc, courseManagement, userManagement);
                        } else {
                            studentMenu(sc, loggedIn, enrollment);
                        }
                    } else {
                        System.out.println(" Login failed!");
                    }
                    break;

                case 3:
                    running = false;
                    System.out.println(" Goodbye");
                    break;

                default:
                    System.out.println("⚠ Invalid choice");
            }
        }
        sc.close();
    }

    private static void adminMenu(Scanner sc, CourseManagement courseManagement, UserManagement userManagement) {
        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Course");
            System.out.println("2. Delete Course");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Courses");
            System.out.println("5. Logout");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Duration: ");
                    String cdur = sc.nextLine();
                    courseManagement.addCourse(new CourseModel(cid, cname, cdur));
                    break;
                case 2:
                    System.out.print("Enter Course ID: ");
                    int delCid = sc.nextInt();
                    courseManagement.deleteCourse(delCid);
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    int delSid = sc.nextInt();
                    userManagement.deleteStudent(delSid);
                    break;
                case 4:
                    System.out.println("Available Courses:");
                    for (CourseModel c : courseManagement.getCourses()) {
                        System.out.println("- " + c);
                    }
                    break;
                case 5:
                    adminRunning = false;
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
        }
    }

    private static void studentMenu(Scanner sc, User student, EnrollmentManagement enrollment) {
        boolean studentRunning = true;
        while (studentRunning) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Enroll in Course");
            System.out.println("2. Drop Course");
            System.out.println("3. View My Courses");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Course ID: ");
                    int cid = sc.nextInt();
                    enrollment.addStudentToCourse(student.getUserId(), cid);
                    break;
                case 2:
                    System.out.print("Enter Course ID: ");
                    int dcid = sc.nextInt();
                    enrollment.deleteCourseFromStudent(student.getUserId(), dcid);
                    break;
                case 3:
                    Utils.printCourses(student);
                    break;
                case 4:
                    studentRunning = false;
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
        }
    }
}
