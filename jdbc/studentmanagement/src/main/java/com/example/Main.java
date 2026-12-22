
package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagemnt repo = new StudentManagemnt();

        int choice;

        while (true) {

            System.out.println("1. Register Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = sc.nextInt();

                    Students newStudent = new Students(name, email, age);

                    repo.createStudent(newStudent);

                    break;

                case 2:

                    repo.getAllStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    long searchId = sc.nextLong();

                    repo.getStudentById(searchId);

                    break;

                case 4:

                    System.out.print("Enter Student ID to update: ");
                    long updateId = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String updatedName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String updatedEmail = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int updatedAge = sc.nextInt();

                    Students updatedStudent = new Students(updatedName, updatedEmail, updatedAge);

                    repo.updateStudent(updateId, updatedStudent);

                    break;

                case 5:

                    System.out.print("Enter Student ID to delete: ");
                    long deleteId = sc.nextLong();

                    repo.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Thank you for using Student Management System!");

                    sc.close();

                    return;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}