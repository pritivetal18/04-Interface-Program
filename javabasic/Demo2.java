package javabasic;

public class Demo2 {
	 
	int a;
	int b;

public void addition(){
	int c= a+b;
	System.out.println(c);
	}
 public void multiply()
 {
	 int z=a*b;
	 System.out.println(z);
 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("java");
		Demo2 d=new Demo2();
		d.a=50;
		d.b=20;
		d.addition();
	
		
		Demo2 d1 =new Demo2();
		d1.a=7;
		d1.b=8;
		d1.multiply();
		
		
		
		
		

	}

}
