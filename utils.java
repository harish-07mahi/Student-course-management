package util;

import models.User;
import models.CourseModel;

public class Utils {

    // Print all enrolled courses for a student
    public static void printCourses(User student) {
        if (student.getCourses() == null || student.getCourses().isEmpty()) {
            System.out.println("No courses enrolled.");
        } else {
            System.out.println("Courses enrolled by " + student.getUsername() + ":");
            for (CourseModel c : student.getCourses()) {
                System.out.println("- " + c);
            }
        }
    }
}
