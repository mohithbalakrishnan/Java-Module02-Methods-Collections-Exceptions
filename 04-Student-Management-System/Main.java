import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Course: ");
                        String course = scanner.nextLine();
                        System.out.print("Enter Marks (0-100): ");
                        double marks = scanner.nextDouble();
                        manager.addStudent(new Student(id, name, course, marks));
                        break;

                    case 2:
                        manager.viewAllStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID to update: ");
                        int updateId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter New Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter New Course: ");
                        String newCourse = scanner.nextLine();
                        System.out.print("Enter New Marks (0-100): ");
                        double newMarks = scanner.nextDouble();
                        manager.updateStudent(updateId, newName, newCourse, newMarks);
                        break;

                    case 4:
                        System.out.print("Enter Student ID to delete: ");
                        int deleteId = scanner.nextInt();
                        manager.deleteStudent(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Enter 1-5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric values where required.");
                scanner.nextLine();
            } catch (InvalidStudentDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
