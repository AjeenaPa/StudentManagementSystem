package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static List<Student> studentsList;

	public static Scanner sc = new Scanner(System.in);
	public static int choice;

	public static void main(String[] args) {

		System.out.println("************Student Management System************");
		
		
		do {
			System.out.println("1. Add Student ");
			System.out.println("2. View Student ");
			System.out.println("3. Search Student ");
			System.out.println("4. Update Student ");
			System.out.println("5. Delete Student ");
			System.out.println("6. Sort ");
			System.out.println("7. Exit ");
			System.out.println("Enter search choice: ");
			choice = sc.nextInt();
			sc.nextLine();// consume nextline

			switch (choice) {

			case 1:

				StudentManager.addStudent();
				break;
			case 2:
				StudentManager.viewAllStudent();
				break;
			case 3:System.out.print("Enter the Student ID: ");
				String studentID = sc.nextLine();
				StudentManager.findStudentById(studentID);
				break;
			case 5:
				
				StudentManager.deleteStudent();
				break;
			case 4:
				
				StudentManager.updateStudent();
				break;
			case 6:
				StudentManager.sortByName();
				break;
			case 7:
				System.out.println("Exiting... Goodbye!");
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}

		} while (choice != 7);
		sc.close();
	}

}
