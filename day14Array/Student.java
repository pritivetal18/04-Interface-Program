package day14Array;

import javabasic.Main;

public class Student {
		
	int rollno;
	String name;
	
	public Student (int rollno,String name) {
		super();
		this.rollno=rollno;
		this.name=name;
	}	
	public static void 	main(String args[]) {
		Student stu1=new Student(101,"ABC");
		Student stu2=new Student(102,"XYZ");
		Student stu3=new Student(103,"PQR");
		
		Student stu[]=new Student[3];
		stu[0]=stu1;
		stu[1]=stu2;
		stu[2]=stu3;
		
		for(Student s:stu) {
			System.out.println("Student rollno="+s.rollno);
			System.out.println("Student name="+s.name);
			System.out.println();
		}
}
}