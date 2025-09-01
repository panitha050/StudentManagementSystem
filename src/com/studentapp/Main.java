package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("***** Student Management System *****");
		System.out.println("****** Welcome ******");
		//s1-ref var - unique identification of an object created in Heap Memory
				//1. Student class will be loaded in the memory.
				//2. Istance variable will be created
				//3.Constuctor will be called
				
		Student s1=new Student("Uday P", 22,"S-12");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DevOps");		
		//System.out.println(s1);
		s1.printStudentInfo();
		System.out.println();
		
		System.out.println("============== Student Information ==============");
		Student s2=new Student("Raj", 19,"S-20");
		s2.enrollCourse("Java");
		s2.enrollCourse("DSA");
		//System.out.println(s2);
		s2.printStudentInfo();
		System.out.println();
		
		System.out.println("============== Student Information ==============");
		Student s3=new Student("Katrina", 20,"S-300");
		s3.enrollCourse("Java");
		s3.enrollCourse("DevOps");
		//System.out.println(s2);
		s3.printStudentInfo();
	}

}
