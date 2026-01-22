package controller;

import service.GradeService;
import java.util.Scanner;

public class GradeController {

    private GradeService service = new GradeService();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {
            System.out.println("\n=== Grade Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Average Marks");
            System.out.println("5. Highest Marks");
            System.out.println("6. Lowest Marks");
            System.out.println("7. Grade Category");
            System.out.println("8. Full Report");
            System.out.println("9. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> service.viewAll();
                case 3 -> search();
                case 4 -> calcAvg();
                case 5 -> calcHigh();
                case 6 -> calcLow();
                case 7 -> calcGrade();
                case 8 -> fullReport();
                case 9 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Subjects count: ");
        int n = sc.nextInt();

        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Marks " + (i + 1) + ": ");
                int m = sc.nextInt();
                if (m >= 0 && m <= 100) {
                    marks[i] = m;
                    break;
                }
                System.out.println("0-100 only!");
            }
        }
        service.addStudent(id, name, marks);
    }

    private void search() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        service.reportById(id);
    }

    private void calcAvg() {
        System.out.print("Enter ID: ");
        service.averageById(sc.nextInt());
    }

    private void calcHigh() {
        System.out.print("Enter ID: ");
        service.highestById(sc.nextInt());
    }

    private void calcLow() {
        System.out.print("Enter ID: ");
        service.lowestById(sc.nextInt());
    }

    private void calcGrade() {
        System.out.print("Enter ID: ");
        service.gradeById(sc.nextInt());
    }

    private void fullReport() {
        System.out.print("Enter ID: ");
        service.reportById(sc.nextInt());
    }
}
