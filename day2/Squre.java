package day2;

import java.util.Scanner;

public class Squre {
	
	public void areaofsqure(int s,int p) {
				
		System.out.println("area of squre:="+(s*p));
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a 1st side");
		int s=sc.nextInt();
		System.out.println("Enter a 2nd side");
		int p=sc.nextInt();
		
		Squre sqr=new Squre();
		sqr.areaofsqure(s,p);

	}

}
