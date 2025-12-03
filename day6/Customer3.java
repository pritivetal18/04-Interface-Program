package day6;

import java.util.Scanner;

public class Customer3 {
	int cid;
	String cname;
	String address;
	int mbno;
	String emailid;
	
	public Customer3(int cid,String cname,String address,int mbno,String emailid) {
		this.cid=cid;
		this.cname=cname;
		this.address=address;
		this.mbno=mbno;
		this.emailid=emailid;
	}
	public void cus() {
		System.out.println("cid="+cid);
		System.out.println("cname="+cname);
		System.out.println("address="+address);
		System.out.println("mbno="+mbno);
		System.out.println("emailid="+emailid);
	}

	public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      
      System.out.println("enter a cid");
      int id=sc.nextInt();
      
      System.out.println("enter cname");
      String name=sc.next();
      
      System.out.println("enter aaddress");
      String add=sc.next();
      
      System.out.println("enter mbno");
      int mbno=sc.nextInt();
      
      System.out.println("enter emailid");
      String email=sc.next();
      
      Customer3 c=new Customer3(id,name,add,mbno,email);
      c.cus();
      

	}

}
