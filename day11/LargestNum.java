package day11;

import java.util.Scanner;

public class LargestNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number=");
		int num1=sc.nextInt();
		System.out.println("Enter a number=");
		int num2=sc.nextInt();
		
		String s=(num1>num2)?"Largest number="+num1:"largest number="+num2;
		System.out.println(s);
		

	}

}
