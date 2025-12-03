package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Test1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		Example1 emp1=new Example1();
		Example1 emp2=new Example1();
		Example1 emp3=new Example1();
		Example1 emp4=new Example1();
		
		emp1.setName("Priti");
		emp2.setName("Divya");
		emp3.setName("Shivkanya");
		emp4.setName("Kajal");
		
		System.out.println("Enter 1 for name sort");
		
		int ch=sc.nextInt();
		
		Set<Example1>s=null;
		
		if(ch==1) {
			s=new TreeSet<>(Comparator.comparing(Example1 ::getName));
		}
		s.add(emp1);
		s.add(emp2);
		s.add(emp3);
		s.add(emp4);
		
		for(Example1 s1:s) {
			
			System.out.println(s1.getName());
		}
	
	}

}
