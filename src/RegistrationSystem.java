import java.util.ArrayList;

public class RegistrationSystem {
    private ArrayList<Course> courses;

    public RegistrationSystem() {
        courses = new ArrayList<Course>();
    }

    public void addCourse(Course course) {
        courses.add(course);
        System.out.println("Course added");
    }

    public void displayCourses() {
        if (courses.size() == 0) {
            System.out.println("No courses yet");
            return;
        }

        for (int i = 0; i < courses.size(); i++) {
            System.out.println(courses.get(i));
        }
    }

    public Course findCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                return c;
            }
        }
        return null;
    }

    public void registerStudent(String courseCode) {
        Course c = findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found");
        } else {
            c.registerStudent();
        }
    }

    public void removeStudent(String courseCode) {
        Course c = findCourse(courseCode);
        if (c == null) {
            System.out.println("Course not found");
        } else {
            c.removeStudent();
        }
    }
}
