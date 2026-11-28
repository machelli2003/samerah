import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {
            System.out.println();
            System.out.println("1. Add Course");
            System.out.println("2. Display Courses");
            System.out.println("3. Register Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            String code;

            switch (choice) {
                case 1:
                    System.out.print("Course code: ");
                    code = sc.next();
                    sc.nextLine();

                    System.out.print("Course title: ");
                    String title = sc.nextLine();

                    System.out.print("Credit hours: ");
                    int credits = sc.nextInt();

                    System.out.print("Capacity: ");
                    int cap = sc.nextInt();

                    Course newCourse = new Course(code, title, credits, cap);
                    system.addCourse(newCourse);
                    break;

                case 2:
                    system.displayCourses();
                    break;

                case 3:
                    System.out.print("Course code: ");
                    code = sc.next();
                    system.registerStudent(code);
                    break;

                case 4:
                    System.out.print("Course code: ");
                    code = sc.next();
                    system.removeStudent(code);
                    break;

                case 5:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
