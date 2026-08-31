package org.example;

public class Student {

    private int studentID;
    private String studentName;
    private int age;
    private String department;
    private double marks;

    public Student(int studentID, String studentName, int age, String department, double marks) {

        this.studentID= studentID;
        this.studentName=studentName;
        this.age= age;
        this.department=department;
        this.marks=marks;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
}
