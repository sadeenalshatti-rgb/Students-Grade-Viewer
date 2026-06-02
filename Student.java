package com.mycompan.sisproject;

public class Student {
    private int studentId;
    private String name;
    private String major;
    private double gpa;

    public Student(int studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setMajor(String major) { this.major = major; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + name + 
               " | Major: " + major + " | GPA: " + gpa;
    }
}