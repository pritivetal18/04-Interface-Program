package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Demo01 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		 Employee01 emp1=new Employee01(101,"Rahul",10000);
		 Employee01 emp2=new Employee01(102,"Rohini",20000);
		 Employee01 emp3=new Employee01(103,"Rakesh",30000);
		 Employee01 emp4=new Employee01(104,"Rakul",40000);
		 
		 System.out.println("Enter 1 for ID sort");
		 System.out.println("Enter 2 for Name sort");
		 System.out.println("Enter 3 for Salary sort");
		 
		 int ch=sc.nextInt();
		 
		 Set<Employee01>s=null;
		 if(ch==1) {
			 s=new TreeSet<>(Comparator.comparingInt(Employee01::getEid));
		 }
		 else if(ch==2) {
			 s=new TreeSet<>(Comparator.comparing(Employee01::getName));
		 }
		 else if(ch==3) {
			 s=new TreeSet<>(Comparator.comparingDouble(Employee01::getSalary));
		 }
		 s.add(emp1);
		 s.add(emp2);
		 s.add(emp3);
		 s.add(emp4);
		 for(Employee01 em:s) {
			 System.out.println(em +"\n");
		 }
	}

}
