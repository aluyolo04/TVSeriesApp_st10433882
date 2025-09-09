/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Student_Mark_Management;

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n=== STUDENT GRADE MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Print Report");
            System.out.println("4. Exit");
            System.out.print("Enter option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch(option) {
                case 1: addStudent(scanner); break;
                case 2: searchStudent(scanner); break;
                case 3: printReport(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while(option != 4);
    }

    public static void addStudent(Scanner scanner) {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();

        int[] grades = new int[3];
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter grade for Subject " + (i+1) + ": ");
            grades[i] = scanner.nextInt();
        }
        Student s = new Student(id, name, age, grades);
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public static void searchStudent(Scanner scanner) {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("No student found with ID " + id);
    }

    public static void printReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n=== STUDENT REPORT ===");
            for (Student s : students) {
                System.out.println(s);
                System.out.println("-----------------------");
            }
        }
    }
}
