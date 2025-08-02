package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public void setCourses(List<String> courses) {
		this.courses = courses;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	

	public Student(String name, int age, String studentId) {
		super();
		//if (validAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		//}
	}

	public Student(String name, int age, String studentId, List<String> courses) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.courses = courses;
    }

	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public void printStudentInfo() {
		System.out.println("******Student Info*********");
		System.out.println("Name		: "+getName()+"\n"+
				"Age		: "+getAge()+"\n"+
				"Student ID	: "+getStudentId()+"\n"+
				"Courses	: "+getCourses()+"\n");
	}
	
}
