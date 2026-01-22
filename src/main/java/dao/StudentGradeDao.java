package dao;

import model.StudentGrade;
import java.util.ArrayList;

public class StudentGradeDao {

    private ArrayList<StudentGrade> students = new ArrayList<>();

    public void addStudent(StudentGrade student) {
        students.add(student);
    }

    public ArrayList<StudentGrade> getAllStudents() {
        return students;
    }

    public StudentGrade findById(int id) { 
        for (StudentGrade s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}
