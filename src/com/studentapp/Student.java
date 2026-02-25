package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	private boolean validateStudentId(String studentId) {
		String studentIdRegex = "^[Ss]-[0-9]+$"; // you can write \\d for digits ranging from 0-9 so the regex pattern will
												// look like this: S[]
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid student ID... Use the format Eg... S-1232");
		}
		return false;
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println(name+" is enrolled to: " + course + " sucessfully!!");
			} else {
				System.err.println(name+" is already enrolled to the course: " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("======= Student Data =======");
		System.out.println("Student name " + name);
		System.out.println("Student age " + age);
		System.out.println("Student studentId " + studentId);
		System.out.println("Enrolled courses " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Student"+ name +" age needs to be between 19 and 35");
			return false;
		}

	}

	public boolean validateName(String name) {
		// ^ represents starts with
		// [] can consists of
		// can include anything between a-z and A-Z
		// \\s means can include space
		// + means combination of these
		// ends with combination of these

		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid name!! Please enter alphabets only");
			return false;
		}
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

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid course name!!! Please select course from the List !! [Java, DSA, DevOps]");
			return false;
		}
	}

}
