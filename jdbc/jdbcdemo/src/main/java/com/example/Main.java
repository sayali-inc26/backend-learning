package com.example;

public class Main {
    public static void main(String[] args) {
        StudentRepository repo = new StudentRepository();

        Student newStudent = new Student("Rohit", "rohit@gmail.com", 27);
        repo.createStudent(newStudent);

        repo.getStudentById(8L);

        Student updatedStudent = new Student("Rohit Negi", "rohit@gmail.com", 26);
        repo.updateStudent(8L, updatedStudent);

        repo.deleteStudent(8L);
    }
}