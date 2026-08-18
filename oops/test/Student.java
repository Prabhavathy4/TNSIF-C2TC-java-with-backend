package com.tnsif.oops.test;

public class Student {
private int studentId;
private double marks;
// Constructor
public Student(int studentId, double marks) {
this.studentId = studentId;
this.marks = marks;
}
// Getters
public int getStudentId() {
return studentId;
}
public double getMarks() {
return marks;
}
// Method to update marks
public void updateMarks(double newMarks) {
this.marks = newMarks;
}
}