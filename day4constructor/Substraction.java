package day4constructor;

public class Substraction{
	
	int x;
	int y;
	
	public Substraction(int x,int y) {
		this.x=x;
		this.y=y;
		
	}
	public void sub() {
		int z=x-y;
		System.out.println(z);
	}
	public static void main(String args[]) {
		
		Substraction s=new Substraction(700,400);
		s.sub();
		Substraction s1=new Substraction(1000,800);
		s1.sub();
		
		
		
	}
	
}