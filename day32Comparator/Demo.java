package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Demo {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		
		Set<Employee> em =null;
		
		System.out.println("___select___\n" + "1 Eid sort \n" + "2 Name sort");
		
		int ch=sc.nextInt();
		
		if(ch==1) {
			
			Comparator<Employee> cr1 = Comparator.comparingInt(Employee :: getEid);
			em = new TreeSet<>(cr1);
		}
		else if(ch==2) {
			
			Comparator<Employee> Cr2 = Comparator.comparing(Employee::getName);
			em = new TreeSet<>(Cr2);
		}
		
		Employee e1=new Employee();
		
		e1.setEid(1);
		e1.setName("Priya");
		
		Employee e2=new Employee();
		e2.setEid(2);
		e2.setName("Priti");
		
		Employee e3=new Employee();
		e3.setEid(3);
		e3.setName("Sagar");
		
		em.add(e1);
		em.add(e2);
		em.add(e3);
		
		for(Employee pr:em) {
			System.out.println(pr.getEid());
			System.out.println(pr.getName());
		}
	}

}
