package day13;

import java.util.Scanner;

public class Sumandavg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a 5 numbers=");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		int num4=sc.nextInt();
		int num5=sc.nextInt();
		int sum,average;
		
		sum=num1+num2+num3+num4+num5;
		System.out.println("sum="+sum);
		average=sum/5;
		System.out.println("average="+average);

	}

}
