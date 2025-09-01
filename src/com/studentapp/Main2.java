package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.management.RuntimeErrorException;

public class Main2 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("***** Student Management System *****");
		System.out.println("****** Welcome ******");
		// s1-ref var - unique identification of an object created in Heap Memory
		// 1. Student class will be loaded in the memory.
		// 2. Istance variable will be created
		// 3.Constuctor will be called

		studentList = new ArrayList<Student>();

		Student s1 = new Student("Uday P", 22, "S-10");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DevOps");

		Student s2 = new Student("Raj", 19, "S-20");
		s2.enrollCourse("Java");
		s2.enrollCourse("DSA");

		Student s3 = new Student("Katrina", 20, "S-30");
		s3.enrollCourse("Java");
		s3.enrollCourse("DevOps");

		Student s4 = new Student("Anitha", 28, "S-40");
		s4.enrollCourse("Java");
		s4.enrollCourse("DevOps");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		Student result = findStudentById("S-40");
		System.out.println("Result " + result);
		
		sortByName();
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator=(o1,o2) -> o1.getName().compareTo(o2.getName());
				/*
				 * new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				
				return o1.getName().compareTo(o2.getName());
			} 	
			};		
				
			 */
		
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findStudentById(String studentId){
		
		Student result = null;
		try {
			result=studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
			.findFirst()
			.orElseThrow(()-> new RuntimeException("No Data Found"));			
		
		}catch(RuntimeException e) {
			
			System.err.println("Student with ID " +studentId+ " not fiound");
		}
		return result;
	}
}
