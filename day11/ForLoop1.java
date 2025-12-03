package day11;

import java.util.Scanner;

public class ForLoop1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		  int j=1;
		System.out.println("Enter a number");
		int num=sc.nextInt();
		
		for(j=1;j<=10;j++) {
			System.out.println(j*num+" ");
		}
		

	}

}
