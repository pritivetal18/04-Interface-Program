package day6;

import java.util.Scanner;

public class Employee2 {
	
	int eid;
	String ename;
	double salary;
	String designation;
	String companyname;
		
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("eid");
		int e=sc.nextInt();
		
		System.out.println("ename");
		String s=sc.next();
		
		System.out.println("salary");
		double d=sc.nextDouble();
		
		System.out.println("designation");
		String b= sc.next();
		
		System.out.println("companyname");
		String n= sc.next();
		
		System.out.println(e);
		System.out.println(s);
		System.out.println(d);
		System.out.println(n);
		
		

	}

}
