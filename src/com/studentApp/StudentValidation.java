package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StudentValidation {

//	public static void enrollCources(String course) {
//		if (validCourseName(course)) {
//			if (!courses.contains(course)) {
//				courses.add(course);
//				System.out.println("Student enrolled to the course ' " + course + " ' successfully");
//			}
//		} else
//			System.out.println("Student already enrolled into the cource" + course);
//
//	}
	
	
	public static boolean validAge(int age) {
		if (age >= 18 && age <= 35)
			return true;
		else {
			System.out.println("Invalid age; age should be between 18 to 35");
			return false;
		}
	}

	public static boolean validName(String name) {

		String nameRegex = "^[A-Za-z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher matcherName = namePattern.matcher(name);
		if (matcherName.matches())
			return true;
		else {
			System.out.println("Invalid name! Please enter only Alphabets");
			return false;
		}
	}

	public static boolean validStudentId(String studentId) {
		// TODO Auto-generated method stub
		String studentIdRegex = "S-\\d+$"; // S-123
		Pattern studentIDPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIDPattern.matcher(studentId);
		if (studentIdMatcher.matches())
			return true;
		else {
			System.out.println("Enter valid student ID !");
			return false;
		}

	}

	public static boolean validCourseName(String course) {
		
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("Python")
				|| course.equalsIgnoreCase("Javascript")) {
			return true;
		} else {
			System.out.println("Invalid course "+course +" ! ; Please select a valid course from the List[Java,Python, Javascript]");
			return false;
		}
	}
	
}
