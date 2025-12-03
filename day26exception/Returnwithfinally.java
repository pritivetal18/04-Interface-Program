package day26exception;

public class Returnwithfinally {
	public int m1() {
		int x=10;
		System.out.println("m1-start");
	
	try {
		System.out.println("try-block");
		return x;
	}

	finally {
		x=100;
		System.out.println("finally block ="+ x);
		//return x;
	}
	}

	public static void main(String[] args) {
		 Returnwithfinally r=new  Returnwithfinally();
		 int y=r.m1();
		 System.out.println(y);

	}

}
