public class Course {
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private int capacity;
    private int registeredStudents;

    public Course(String courseCode, String courseTitle, int creditHours, int capacity) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.creditHours = creditHours;
        this.capacity = capacity;
        this.registeredStudents = 0;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredStudents() {
        return registeredStudents;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours > 0) {
            this.creditHours = creditHours;
        } else {
            System.out.println("Credit hours must be more than 0");
        }
    }

    public void setCapacity(int capacity) {
        if (capacity > 0 && capacity >= registeredStudents) {
            this.capacity = capacity;
        } else {
            System.out.println("Invalid capacity");
        }
    }

    public void registerStudent() {
        if (registeredStudents < capacity) {
            registeredStudents++;
            System.out.println("Student registered");
        } else {
            System.out.println("Course is full");
        }
    }

    public void removeStudent() {
        if (registeredStudents > 0) {
            registeredStudents--;
            System.out.println("Student removed");
        } else {
            System.out.println("No students in this course");
        }
    }

    public int getAvailableSlots() {
        return capacity - registeredStudents;
    }

    public String toString() {
        return courseCode + " - " + courseTitle
                + " | Credits: " + creditHours
                + " | Enrolled: " + registeredStudents + "/" + capacity
                + " | Slots left: " + getAvailableSlots();
    }
}
