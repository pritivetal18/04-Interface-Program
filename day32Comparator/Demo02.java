package day32Comparator;

import java.util.Comparator;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Demo02 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		Customer cs1=new Customer(1,"Raghav",30000);
		Customer cs2=new Customer(2,"Ragini",40000);
		Customer cs3=new Customer(3,"Keshav",50000);
		
		int ch=sc.nextInt();
		
		System.out.println("Enter 1 id sort");
		System.out.println("Enter 2 name sort");
		System.out.println("Enter 3 salary sort");
		
		Set<Customer>s=null;
		if(ch==1) {
			s=new TreeSet<>((cus1,cus2)->cus1.getCid()-cus2.getCid());
		}
		else if(ch==2) {
			s=new TreeSet<>((cus1,cus2)->cus1.getName().compareTo(cus2.getName()));
		}
		else if(ch==3) {
			s=new TreeSet<>((cus1,cus2)->(int)(cus1.getSalary()-cus2.getSalary()));
		}
		
		s.add(cs1);
		s.add(cs2);
		s.add(cs3);
		for(Customer cu:s) {
			System.out.println(cu +"\n");
		}
	}

}
