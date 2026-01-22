package util;

import model.StudentGrade;

public class ReportGenerator {

    public static void generate(StudentGrade s) {
        int[] m = s.getMarks();

        double avg = GradeCalculator.average(m);

        System.out.println("\n--- Performance Report ---");
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Average: " + avg);
        System.out.println("Highest: " + GradeCalculator.highest(m));
        System.out.println("Lowest: " + GradeCalculator.lowest(m));
        System.out.println("Grade: " + GradeCalculator.grade(avg));
        System.out.println("--------------------------");
    }
}
