package day6;

public class Employee {
	
	int eid;
	String ename;
	double esalary;
	String designation;
	String companyname;
	
	public void showEmpInfo() {
		System.out.println("Employee id=:"+eid);
		System.out.println("Employee name=:"+ename);
		System.out.println("Employee salary=:"+esalary);
		System.out.println("Employee designation=:"+designation);
		System.out.println("Employee companyname=:"+companyname);


	}
	public static void main(String[] args) {
		
		Employee e=new Employee();
		e.eid=2;
		e.ename="priti";
		e.esalary=70000;
		e.designation="manager";
		e.companyname="google";
		
		e.showEmpInfo();
		
		
	
		

	}

}
