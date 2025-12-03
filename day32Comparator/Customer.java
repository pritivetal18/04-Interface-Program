package day32Comparator;

public class Customer {
	
	private int cid;
	private String name;
	private double salary;
	
	public Customer(int cid,String name,double salary) {
		this .cid=cid;
		this.name=name;
		this.salary=salary;
	}
	public String toString() {
		return "Customer[cid= "+cid+",name= "+name+",salary="+salary+"]";
	}
	
		public int getCid() {
			return cid;
		}
		public String getName() {
			return name;
		}
		
		public double getSalary() {
			return salary;
		}
	

}
