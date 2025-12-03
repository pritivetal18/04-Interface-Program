package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Demo {

	public static void main(String[] args) {
		
		Employee emp1=new Employee(1,"Priti",20000.241);
		
		Employee emp2=new Employee(2,"Sujit",40000.56);
		
		Employee emp3=new Employee(3,"Kunal",10000.34);
		
		Set<Employee> s=new TreeSet<>();
		s.add(emp1);
		s.add(emp2);
		s.add(emp3);
		
		 for(Employee emp:s) {
			 
		System.out.println(emp +"\n");
		
		 }
	}

}
