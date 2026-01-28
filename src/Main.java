import model.Student;
import service.IStudentService;
import service.StudentServiceImpl;
import exception.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final IStudentService service = new StudentServiceImpl();

    public static void main(String[] args) {

        printHeader("STUDENT MANAGEMENT SYSTEM");

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1 -> addStudent();

                case 2 -> viewStudents();

                case 3 -> searchStudent();

                case 4 -> updateStudent();

                case 5 -> deleteStudent();

                case 6 -> {
                    showExit();
                    running = false;
                }

                default -> System.out.println("Invalid choice!");
            }

            if (running) pause();
        }

        scanner.close();
    }

    private static void showMenu() {

        printHeader("MAIN MENU");

        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }



    private static void addStudent() {

        printHeader("ADD STUDENT");

        try {

            int id = readInt("ID: ");

            scanner.nextLine();
            System.out.print("Name: ");
            String name = scanner.nextLine();

            int age = readInt("Age: ");

            scanner.nextLine();
            System.out.print("Course: ");
            String course = scanner.nextLine();

            System.out.print("Marks: ");
            double marks = scanner.nextDouble();

            Student s = new Student(id, name, age, course, marks);

            service.addStudent(s);

            System.out.println("Student added successfully.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            scanner.nextLine();
        }
    }


    private static void viewStudents() {

        printHeader("ALL STUDENTS");

        try {

            Student[] list = service.viewAllStudents();

            if (list.length == 0) {
                System.out.println("No students found.");
            } else {
                ((StudentServiceImpl) service).displayAllStudents();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchStudent() {

        printHeader("SEARCH STUDENT");

        try {

            int id = readInt("Enter ID: ");

            Student s = service.searchStudentById(id);

            ((StudentServiceImpl) service).displayStudent(s);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateStudent() {

        printHeader("UPDATE STUDENT");

        try {

            int id = readInt("Enter ID: ");

            Student old = service.searchStudentById(id);

            System.out.println("Current Details:");
            ((StudentServiceImpl) service).displayStudent(old);

            scanner.nextLine();

            System.out.print("New Name: ");
            String name = scanner.nextLine();

            int age = readInt("New Age: ");

            scanner.nextLine();
            System.out.print("New Course: ");
            String course = scanner.nextLine();

            System.out.print("New Marks: ");
            double marks = scanner.nextDouble();

            Student updated = new Student(id, name, age, course, marks);

            service.updateStudent(id, updated);

            System.out.println("Updated Successfully.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            scanner.nextLine();
        }
    }

    private static void deleteStudent() {

        printHeader("DELETE STUDENT");

        try {

            int id = readInt("Enter ID: ");

            Student s = service.searchStudentById(id);

            ((StudentServiceImpl) service).displayStudent(s);

            scanner.nextLine();

            System.out.print("Confirm (yes/no): ");
            String ans = scanner.nextLine();

            if (ans.equalsIgnoreCase("yes")) {
                service.deleteStudent(id);
                System.out.println("Deleted.");
            } else {
                System.out.println("Cancelled.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            scanner.nextLine();
        }
    }

    private static int readInt(String msg) {

        while (true) {

            try {
                System.out.print(msg);
                return scanner.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("Enter valid number!");
                scanner.nextLine();
            }
        }
    }

    private static void printHeader(String title) {

        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));
    }

    private static void pause() {

        System.out.print("\nPress Enter...");
        scanner.nextLine();
        scanner.nextLine();
    }

    private static void showExit() {

        printHeader("EXIT");

        System.out.println("Total Students: " + service.getTotalStudents());
        System.out.println("Thank You!");
    }
}
