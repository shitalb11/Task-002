package model;

public class StudentGrade {

    private int id;
    private String name;
    private int[] marks;

    public StudentGrade(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }
}
