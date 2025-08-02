package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class StudentManager{

	public static List<Student> studentList = new ArrayList<>();
	public static Scanner sc = new Scanner(System.in);
	

	public static void addStudent() {
		List<String> coursesList = new ArrayList<>();
		// 1. Name
		String name;
		
		while (true) {
			System.out.print("Enter Student name: ");
			name = sc.nextLine();
			if (StudentValidation.validName(name)) {
				break;
			}
		}

		// 2. Age
		int age;
		while (true) {
			System.out.print("Enter Age: ");
			age = sc.nextInt();
			sc.nextLine(); // clear buffer
			if (StudentValidation.validAge(age)) {
				break;
			}

		}

		// 3. Student ID
		String studentId;
		while (true) {
			System.out.print("Enter Student ID (e.g. S-101): ");
			studentId = sc.nextLine();
			if (StudentValidation.validStudentId(studentId)) {
				break;
			}
		}

		// 4. Courses
		while (true) {
			System.out.print("Enter courses from the list [Java, Python, Javascript], separated by commas: ");
		    String courseInput = sc.nextLine();
		    String[] enteredCourses = courseInput.split(",");

		    for (String c : enteredCourses) {
		        String trimmed = c.trim();
		        if (StudentValidation.validCourseName(trimmed)) {
		            coursesList.add(trimmed);
		        }
		    }

		    if (!coursesList.isEmpty()) {
		        break;
		    } else {
		        System.out.println("No valid course entered. Please try again.");
		    }
		}

		Student newStudent= new Student(name, age, studentId, coursesList);
		studentList.add(newStudent);
		System.out.println("Student Added successfully");
		//printStudentInfo(newStudent);
		newStudent.printStudentInfo();
		
	}

	public static void printStudentInfo(Student student) {
		System.out.println("******Student Info*********");
		System.out.println("Name		: "+student.getName()+"\n"+
				"Age		: "+student.getAge()+"\n"+
				"Student ID	: "+student.getStudentId()+"\n"+
				"Courses	: "+student.getCourses()+"\n");
	}
	public static void viewAllStudent() {
		if (studentList.isEmpty())
			System.out.println("No student found !");
		else {
				System.out.println("__________Student Records___________");
				for (Student student : studentList) 
						//printStudentInfo(student);
					student.printStudentInfo();
		}
	}

	public static Student findStudentById(String studentID) {
		
		Student student = null;
		try {
			student = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentID)).findFirst()
					.orElseThrow(() -> new RuntimeException("No item found !"));
		} catch (RuntimeException e) {
			System.err.println("Student ID with " + studentID + " not found..");
		}

		//printStudentInfo(student);
		student.printStudentInfo();
		return student;
	}

		
	public static void deleteStudent() {
		System.out.println("Enter the student that need to be deleted:");
		String studentId = sc.nextLine();
		Student student= findStudentById(studentId);
		if(student!=null) {
			studentList.remove(student);
			System.out.println("Student Id "+student+" removed successfully");
		}
		viewAllStudent();		
	}
	
	public static void updateStudent() {
		System.out.println("Enter Student ID whose record have to be updated:");
		String studentId= sc.nextLine();
		Student student = findStudentById(studentId);
		List<String> courseList=new ArrayList<>();
		String name=null;
		int age=0;
		System.out.println("Student record before change");
		student.printStudentInfo();
		if(student!=null) {
				System.out.print("Enter Student name: ");
				name = sc.nextLine();
				System.out.print("Enter Age: ");
				age = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter the courses from the list [Java,Python, Javascript] :");
				String courseInput = sc.nextLine();
				for (String c : courseInput.split(",")) {
					String modifiedString = c.trim();
					if (StudentValidation.validCourseName(modifiedString))
						courseList.add(modifiedString);
				}
			
		
			student.setName(name);
			student.setAge(age);
			student.setStudentId(studentId);
			student.setCourses(courseList);
		}
		System.out.println("Student record updated!");
		student.printStudentInfo();
	}
	
	
	public static void sortByName() {

		Comparator<Student> studentComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

//		Comparator<Student> studentComparator = new Comparator<Student>() {
//			
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//				return o1.getName().compareTo(o2.getName());
//			}
//		};

		Collections.sort(studentList, studentComparator);
		System.out.println(studentList);
	}

}
