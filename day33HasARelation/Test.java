package day33HasARelation;

public class Test {

	public static void main(String[] args) {
		
		Laptop l = new Laptop(65743,"hp","Grey",50000);
		
		Employee e = new Employee(101,"John","developer",60000,l);
		
		System.out.println("Employee id="+e.id);
		System.out.println("Employee name="+e.name);
		System.out.println("Employee designation="+e.designation);
		System.out.println("Employee salary="+e.salary);
        
		
		System.out.println("Laptop id="+l.lid);
		System.out.println("Laptop name="+l.lapname);
		System.out.println("Laptop color="+l.color);
		System.out.println("Laptop price="+l.price);
	}
	

}
	