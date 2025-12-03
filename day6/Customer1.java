package day6;

public class Customer1 {
	
	int cid;
	String cname;
	String address;
	int mbno;
	String emailid;
	
	public Customer1(int cid,String cname,String address,int mbno,String emailid) {
		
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
		
		Customer1 c=new Customer1(2,"ajay","akurdi",12345678,"sujitgadekar@gmail.com");
		c.cus();
		
		


	}

}
