package day8setget;


public class Employee1 {
	
public static void main(String[] args) {
		Employee s=new Employee();
		s.setId(1);
		s.setName("abc");
		s.setSalary(60000.0f);

		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println(s.getsalary());
	}


}
