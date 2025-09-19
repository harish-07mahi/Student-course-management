package features;
import models.User;
import models.CourseModel;
import models.LoginModel;

public class EnrollmentManagement {
    private UserManagement userManagement;
    private CourseManagement courseManagement;

    public EnrollmentManagement(UserManagement userManagement, CourseManagement courseManagement) {
        this.userManagement = userManagement;
        this.courseManagement = courseManagement;
    }

    public void register(User user) {
        userManagement.addUser(user);
    }

    public User login(LoginModel login) {
        for (User u : userManagement.getUsers()) {
            if (u.getEmail().equals(login.getEmail()) && u.getPassword().equals(login.getPassword())) {
                return u;
            }
        }
        return null;
    }

    public void addStudentToCourse(int userId, int courseId) {
        User student = userManagement.getUserById(userId);
        CourseModel course = courseManagement.getCourseById(courseId);

        if (student == null) {
            System.out.println("Student not found! Please register the student first.");
        } else if (course == null) {
            System.out.println("Course not found! Please add the course first as Admin.");
        } else {
            student.enrollCourse(course);
            System.out.println("Enrolled " + student.getUsername() + " in " + course.getCourseName());
        }
    }

    public void deleteCourseFromStudent(int userId, int courseId) {
        User student = userManagement.getUserById(userId);
        if (student == null) {
            System.out.println("Student not found!");
        } else {
            student.dropCourse(courseId);
            System.out.println("Course removed from student.");
        }
    }
}
