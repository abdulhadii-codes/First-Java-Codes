
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static class Student {
        int id;
        String name;
        String department;
        int age;
        double marks;

        Student(int id, String name, String department,
                int age, double marks) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.age = age;
            this.marks = marks;
        }

        String getGrade() {
            if (marks >= 90) return "A+";
            else if (marks >= 80) return "A";
            else if (marks >= 70) return "B";
            else if (marks >= 60) return "C";
            else if (marks >= 50) return "D";
            else return "F";
        }

        void display() {
            System.out.println("----------------------------");
            System.out.println("Student ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);
            System.out.println("Age: " + age);
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + getGrade());
        }
    }

    static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (findStudent(id) != null) {
            System.out.println("This ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Age: ");
        int age = input.nextInt();

        System.out.print("Enter Marks: ");
        double marks = input.nextDouble();

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid age or marks!");
            return;
        }

        Student student = new Student(
            id, name, department, age, marks
        );

        students.add(student);

        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        System.out.println("\n--- All Students ---");

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.display();
        }
    }

    static Student findStudent(int id) {
        for (Student student : students) {
            if (student.id == id) {
                return student;
            }
        }

        return null;
    }

    static void searchStudent() {
        System.out.println("\n--- Search Student ---");

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student student = findStudent(id);

        if (student != null) {
            System.out.println("Student Found!");
            student.display();
        } else {
            System.out.println("Student not found.");
        }
    }

    static void updateStudent() {
        System.out.println("\n--- Update Student ---");

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        student.name = input.nextLine();

        System.out.print("Enter New Department: ");
        student.department = input.nextLine();

        System.out.print("Enter New Age: ");
        int age = input.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = input.nextDouble();

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid information!");
            return;
        }

        student.age = age;
        student.marks = marks;

        System.out.println("Student updated successfully!");
    }

    static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student student = findStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void calculateAverage() {
        System.out.println("\n--- Average Marks ---");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        double total = 0;

        for (Student student : students) {
            total += student.marks;
        }

        double average = total / students.size();

        System.out.println("Total Students: " + students.size());
        System.out.println("Average Marks: " + average);
    }

    static void showTopper() {
        System.out.println("\n--- Top Student ---");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student topper = students.get(0);

        for (Student student : students) {
            if (student.marks > topper.marks) {
                topper = student;
            }
        }

        System.out.println("Top Student:");
        topper.display();
    }

    static void showMenu() {
        System.out.println("\n================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Calculate Average Marks");
        System.out.println("7. Show Top Student");
        System.out.println("8. Exit");
        System.out.println("================================");
        System.out.print("Enter Your Choice: ");
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Student Management System!");

        int choice;

        do {
            showMenu();

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    calculateAverage();
                    break;

                case 7:
                    showTopper();
                    break;

                case 8:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        input.close();
    }
}
