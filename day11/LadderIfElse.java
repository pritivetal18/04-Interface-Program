package day11;

import java.util.Scanner;

public class LadderIfElse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a  number");
		int num=sc.nextInt();
		
		String s=(num>0)?"Number is positive"+num:(num<0)?"Number is negative"+num:"number is zero";
		System.out.println(s);

	}

}
