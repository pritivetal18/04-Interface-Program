package day4constructor;

public class WithoutConstructor {
	int x;
	int y;
	
	public void addition() {
		int z=x+y;
		System.out.println(z);
	}
	public static void main(String args[]) {
		WithoutConstructor c=new WithoutConstructor();
		c.x=400;
		c.y=100;
		
		WithoutConstructor c1=new WithoutConstructor();
		c1.x=500;
		c1.y=600;
		
		c.addition();
		c1.addition();
		

		
	}
		

	

}
