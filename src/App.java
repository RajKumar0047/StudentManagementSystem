// package com.sms.main;

import java.util.Scanner;

import models.Student;

import service.LoginService;

import service.StudentServices;

import service.StudentServicesImpl;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LoginService loginService = new LoginService();

        StudentServices serv = new StudentServicesImpl();

        System.out.println("=== Welcome to Student Management System  ===");

        System.out.println("\n------ Login ------");

        System.out.print("Enter username: ");

        String username = scanner.nextLine();

        System.out.print("Enter password: ");

        String password = scanner.nextLine();

        if (!loginService.authenticate(username, password)) {

            System.out.println("Invalid credentials. Access denied.");

            scanner.close();

            return;

        }

        System.out.println("Login successful! Welcome, " + username + " (" + loginService.getUserRole(username) + ")");

        serv.AddStudent("Ankita", 88, "CSE");

        serv.AddStudent("Isha", 76, "ECE");

        serv.AddStudent("Roza", 92, "MECH");

        serv.AddStudent("Sneha", 81, "IT");

        serv.AddStudent("Swati", 67, "CSE");

        serv.AddStudent("Sradha", 73, "ECE");

        serv.AddStudent("Ritika", 85, "CSE");

        serv.AddStudent("Aman", 78, "IT");

        serv.AddStudent("Priya", 91, "ECE");

        serv.AddStudent("Kunal", 69, "MECH");

        serv.AddStudent("Divya", 74, "CIVIL");

        serv.AddStudent("Nikhil", 88, "CSE");

        serv.AddStudent("Meera", 82, "IT");

        serv.AddStudent("Arjun", 79, "EEE");

        serv.AddStudent("Tanvi", 93, "ECE");

        serv.AddStudent("Harsh", 65, "MECH");

        serv.AddStudent("Bhavya", 84, "CSE");

        serv.AddStudent("Rohan", 77, "EEE");

        serv.AddStudent("Neha", 90, "IT");

        serv.AddStudent("Yash", 68, "MECH");

        serv.AddStudent("Simran", 86, "ECE");

        serv.AddStudent("Aditya", 72, "CIVIL");

        serv.AddStudent("Pooja", 80, "CSE");

        serv.AddStudent("Manav", 75, "IT");

        serv.AddStudent("Kritika", 89, "ECE");

        serv.AddStudent("Sahil", 70, "MECH");

        boolean running = true;

        while (running) {

            System.out.println("\nStudent Menu:");

            System.out.println("1. View All Students");

            System.out.println("2. Find Student by ID");

            System.out.println("3. Filter Students by Major");

            System.out.println("4. Check if All Students Are Passing");

            System.out.println("5. Update Student Grade");

            System.out.println("6. Delete Student");

            System.out.println("7. Get Any Student in Major");

            System.out.println("8. Help");

            System.out.println("9. Exit");

            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:

                    System.out.println("\nAll students:");

                    for (Student s : serv.getAllStudents()) {

                        System.out.println(s);

                    }

                    break;

                case 2:

                    System.out.print("Enter student ID: ");

                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.println(serv.findStudentBtId(id));

                    break;

                case 3:

                    System.out.print("Enter major: ");

                    String major = scanner.nextLine();

                    System.out.println("Students in " + major + ": " + serv.getStudentNamesByMajor(major));

                    break;

                case 4:

                    System.out.print("Enter passing mark: ");

                    int passMark = scanner.nextInt();

                    scanner.nextLine();

                    System.out.println("All passing > " + passMark + ": " + serv.areAllStudentPassing(passMark));

                    break;

                case 5:

                    System.out.print("Enter student ID to update: ");

                    int updateId = scanner.nextInt();

                    System.out.print("Enter new grade: ");

                    int newGrade = scanner.nextInt();

                    scanner.nextLine();

                    serv.updateStudentGrade(updateId, newGrade);

                    System.out.println("Grade updated.");

                    break;

                case 6:

                    System.out.print("Enter student ID to delete: ");

                    int deleteId = scanner.nextInt();

                    scanner.nextLine();

                    serv.deleteStudent(deleteId);

                    System.out.println("Student deleted.");

                    break;

                case 7:

                    System.out.print("Enter major: ");

                    String anyMajor = scanner.nextLine();

                    System.out.println("Any student in " + anyMajor + ": " + serv.getAnyStudentInMajor(anyMajor));

                    break;

                case 8:

                    System.out.println("Help: Use the menu options to manage student records.");

                    break;

                case 9:

                    System.out.println("Exiting... Goodbye!");

                    running = false;

                    break;

                default:

                    System.out.println("Invalid option. Try again.");

            }

        }

        scanner.close();

    }

}
