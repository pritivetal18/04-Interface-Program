package day6;

public class Employee1 {
	
	int eid;
	String ename;
	double salary;
	String designation;
	String companyname;
	
	public Employee1(int eid,String ename,double salary,String designation,String companyname) {
		this.eid=eid;
		this.ename=ename;
		this.salary=salary;
		this.designation=designation;
		this.companyname=companyname;
	}
	public void emp() {
		System.out.println("eid=:"+eid);
		System.out.println("ename=:"+ename);
		System.out.println("salary=:"+salary);
		System.out.println("designation=:"+designation);
		System.out.println("companyname=:"+companyname);
	}
	
	public static void main(String[] args) {
		Employee1 e=new Employee1(2,"abc",50000,"manager","Infosys");
		
		Employee1 e1=new Employee1(3,"pqr",65000,"clerk","TCS") ;
		
		e.emp();
		e1.emp();

	}

}
