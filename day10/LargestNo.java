package day10;

public class LargestNo {

	public static void main(String[] args) {
		int num1=25;
		int num2=35;
		int num3=29;
		
		if(num1>num2 && num1>num3) {
			System.out.println("largest number is"+num1);
			
		}
		if(num2>num1 && num2>num3) {
			System.out.println("largest number is"+num2);
		}
		if(num3>num1 && num3>num2) {
			System.out.println("largest number is"+num3);
		}

	}

}
