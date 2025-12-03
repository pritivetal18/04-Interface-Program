package day8setget;

public class A {
	
	private int count;
	
	public void setCount(int count) {
		this.count=count;
	}
	public int getCount() {
		return count;
		
	}

	public static void main(String[] args) {
		
		A a=new A();
		a.setCount(2);
		
		System.out.println(a.getCount());
		

	}

}
