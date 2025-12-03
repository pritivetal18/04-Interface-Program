package day6;

public class Customer {
	
	int cid;
	String cname;
	String address;
	int mbno;
	String emailid;
	
	public void cus() {
		System.out.println("cid="+cid);
		System.out.println("cname="+cname);
		System.out.println("address="+address);
		System.out.println("mbno="+mbno);
		System.out.println("emailid="+emailid);
	}

	public static void main(String[] args) {
		
		Customer c=new Customer();
		c.cid=5;
		c.cname="priti";
		c.address="xyz";
		c.mbno=932203387;
		c.emailid="ajayvetal232@gmail.com";
		
		
		c.cus();
		

	}

}
