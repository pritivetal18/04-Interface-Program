package day32Comparator;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;


public class Test2 {

	public static void main(String[] args) {
		
    Scanner sc=new Scanner(System.in);
		
		Example2 emp1=new Example2(40000);
		Example2 emp2=new Example2(50000);
		Example2 emp3=new Example2(60000);
		Example2 emp4=new Example2(45000);
		
	
		System.out.println("Enter 1 for salary sort");
		
		int ch=sc.nextInt();
		
		Set<Example2>ex=null;
		
		if(ch==1) {
			ex=new LinkedHashSet<>(Comparator.comparingDouble(Example2 ::getSalary));
		}
		ex.add(emp1);
		ex.add(emp2);
		ex.add(emp3);
		ex.add(emp4);
		
		for(Example2 s1:ex) {
			
			System.out.println(s1+"\n");
		}

	}

}
