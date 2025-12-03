package day2;

import java.util.Scanner;

public class Rectangle {
	
	public void areaofrectangle(int l,int b) {
		
		
		System.out.println("area of rectangle:="+(l*b));
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length");
		int l=sc.nextInt();
		
		System.out.println("Enter the breadth");
		int b=sc.nextInt(); 
		
		Rectangle r=new Rectangle();
		r.areaofrectangle(l,b);
		

	}

}
