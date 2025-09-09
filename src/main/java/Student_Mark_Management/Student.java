/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Student_Mark_Management;

import java.util.Arrays;

public class Student extends Person {
    private int[] grades;
    private String studentId;

    public Student(String studentId, String name, int age, int[] grades) {
        super(name, age);
        this.studentId = studentId;
        this.grades = grades;
    }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public int[] getGrades() { return grades; }
    public void setGrades(int[] grades) { this.grades = grades; }
    public double calculateAverage() {
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.length;
    }
    public boolean hasPassed() {
        return calculateAverage() >= 50;
    }
    @Override
    public String toString() {
        return "Student ID: " + studentId +
               ", Name: " + getName() +
               ", Age: " + getAge() +
               ", Grades: " + Arrays.toString(grades) +
               ", Average: " + calculateAverage() +
               ", Passed: " + hasPassed();
    }
}

