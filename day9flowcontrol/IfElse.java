package day9flowcontrol;

import java.util.Scanner;

public class IfElse {
public int num;

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a first number");
		int num1=sc.nextInt();
		
		System.out.println("Enter a second number");
		int num2=sc.nextInt();
		
		if(num1>num2) {
			System.out.println("Num1 is Largest number="+num1);
			
		}
		else {
			System.out.println("num2 is Largest number="+num2);
		}
		

	}

}
