package day32Comparable;

public class Example2 implements Comparable<Example2>{
	
	private int id;
	private String name;
	private double salary;
	

	public Example2(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Example2 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Example2 ex) {
		return (int) (this.salary-ex.salary);
	}
	




}
