package com.mycompan.sisproject;

public class GradeStudent extends Student {
    private String grade;

    public GradeStudent(int studentId, String name, 
                        String major, double gpa) {
        super(studentId, name, major, gpa);
        this.grade = calculateGrade(gpa);
    }

    private String calculateGrade(double gpa) {
        if (gpa >= 90) return "A";
        else if (gpa >= 80) return "B";
        else if (gpa >= 70) return "C";
        else if (gpa >= 60) return "D";
        else return "F";
    }

    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return super.toString() + " | Grade: " + grade;
    }
}