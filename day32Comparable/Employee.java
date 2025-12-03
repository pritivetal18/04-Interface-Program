package day32Comparable;

public class Employee implements Comparable <Employee> {
	
	private int eid;
	private String name;
	private double salary;

	
	public Employee(int eid, String name, double salary) {
		super();
		this.eid = eid;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", salary=" + salary + "]";
	}

	public int compareTo(Employee e) {
		
		//return this.eid-e.eid;// for integer
	     //return this.name.compareTo(e.name);//for string
		return (int)(this.salary-e.salary); //for double
	}
	
	

}
