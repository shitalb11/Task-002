package service;

import dao.StudentGradeDao;
import model.StudentGrade;
import util.GradeCalculator;
import util.ReportGenerator;

public class GradeService {

    private StudentGradeDao dao = new StudentGradeDao();

    public void addStudent(int id, String name, int[] marks) {
        dao.addStudent(new StudentGrade(id, name, marks));
    }

    public StudentGrade getStudent(int id) {
        return dao.findById(id);
    }

    public void viewAll() {
        for (StudentGrade s : dao.getAllStudents()) {
            System.out.println(s.getId() + " - " + s.getName());
        }
    }

    public void averageById(int id) {
        StudentGrade s = getStudent(id);
        if (s != null)
            System.out.println("Average: " +
                    GradeCalculator.average(s.getMarks()));
        else
            System.out.println("Student not found!");
    }

    public void highestById(int id) {
        StudentGrade s = getStudent(id);
        if (s != null)
            System.out.println("Highest: " +
                    GradeCalculator.highest(s.getMarks()));
        else
            System.out.println("Student not found!");
    }

    public void lowestById(int id) {
        StudentGrade s = getStudent(id);
        if (s != null)
            System.out.println("Lowest: " +
                    GradeCalculator.lowest(s.getMarks()));
        else
            System.out.println("Student not found!");
    }

    public void gradeById(int id) {
        StudentGrade s = getStudent(id);
        if (s != null) {
            double avg = GradeCalculator.average(s.getMarks());
            System.out.println("Grade: " +
                    GradeCalculator.grade(avg));
        } else {
            System.out.println("Student not found!");
        }
    }

    public void reportById(int id) {
        StudentGrade s = getStudent(id);
        if (s != null)
            ReportGenerator.generate(s);
        else
            System.out.println("Student not found!");
    }
}
