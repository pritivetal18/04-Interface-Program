package day6;

import java.util.Scanner;

public class Employee3 {
	int empid;
	String ename;
	int salary;
	String designation;
	String companyname;
	
	public Employee3(int empid,String ename,int salary,String designation,String companyname) {
		this.empid=empid;
		this.ename=ename;
		this.salary=salary;
		this.designation=designation;
		this.companyname=companyname;
	}
	public void emp() {
		System.out.println("empid= "+empid);
		System.out.println("ename= "+ename);
		System.out.println("salary= "+salary);
		System.out.println("designation= "+designation);
		System.out.println("companyname= "+companyname);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a employee id");
		int id=sc.nextInt();
		
		System.out.println("enter a ename");
		String ename=sc.next();
		
		System.out.println("enter a salary");
		int salary=sc.nextInt();
		
		System.out.println("enter a designation");
		String designation=sc.next();
		
		System.out.println("enter a companyname");
		String compnyname=sc.next();
					
		Employee3 e=new Employee3(id,ename,salary,designation,compnyname);
		e.emp();
		

	}

}
