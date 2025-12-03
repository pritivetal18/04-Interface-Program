package day23workinterface;

public class Demo6 {

	public static void main(String[] args) {
		Bank b=new SBI();
		b.getInterestRate();
		
		Bank b1=new HDFC();
		b1.getInterestRate();
		
		Bank b2=new ICICI();
		b2.getInterestRate();

	}

}
