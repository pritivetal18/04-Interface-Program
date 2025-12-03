package day33HasARelation;

public class Employee {
	
	int id;
	String name;
	String designation;
	double salary;
	Laptop lap;
	
	public Employee(int id,String name,String designation,double salary, Laptop lap) {
		
		this.id=id;
		this.name=name;
		this.designation=designation;
		this.salary=salary;
		this.lap=lap;
	}

}
