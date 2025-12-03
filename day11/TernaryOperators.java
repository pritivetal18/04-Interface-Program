package day11;

import java.util.Scanner;

public class TernaryOperators {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number ");
		int num=sc.nextInt();
		
		String msg = (num%2==0)?"Even number=":"odd number="+num;
		System.out.println(msg);
		

	}

}
