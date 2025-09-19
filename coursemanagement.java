package features;
import java.util.ArrayList;
import models.CourseModel;

public class CourseManagement {
    private ArrayList<CourseModel> courses = new ArrayList<>();

    public void addCourse(CourseModel course) {
        courses.add(course);
        System.out.println(" Course added: " + course.getCourseName());
    }

    public void deleteCourse(int courseId) {
        courses.removeIf(c -> c.getCourseId() == courseId);
        System.out.println(" Course deleted.");
    }

    public CourseModel getCourseById(int courseId) {
        for (CourseModel c : courses) {
            if (c.getCourseId() == courseId) return c;
        }
        return null;
    }

    public ArrayList<CourseModel> getCourses() {
        return courses;
    }
}
