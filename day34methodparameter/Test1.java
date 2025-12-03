package day34methodparameter;

import java.util.Arrays;
import java.util.List;

public class Test1 {

	public static void main(String[] args) {
		
		Employee emp=new Employee(11,"pk");
		Employee emp1=new Employee(12,"ab");
		Employee emp2=new Employee(13,"pv");
		Employee emp3=new Employee(14,"xy");
		Employee emp4=new Employee(15,"gh");
		
		List<Employee>list=Arrays.asList(emp,emp1,emp2,emp3,emp4);
		
		for(Employee e:list) {
        System.out.println(e);
		}
		
	}

}
