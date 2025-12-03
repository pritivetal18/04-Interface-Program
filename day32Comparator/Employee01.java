package day32Comparator;

public class Employee01 {
	private int eid;
	private String name;
	private double salary;
	
	public Employee01(int eid, String name, double salary) {
		super();
		this.eid = eid;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee01 [eid=" + eid + ", name=" + name + ", salary=" + salary + "]";
	}

	public int getEid() {
		return eid;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}


}
