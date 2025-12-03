package day3;

public class Addition {
	
	public int add(int num1,int num2) {
		int result=num1+num2;
		return result;
	}

	public static void main(String[] args) {
		
		Addition a=new Addition();
		int x =a.add(4, 8);
		System.out.println(x);

	}

}
