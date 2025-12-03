package day2;

import java.util.Scanner;

public class Triangle {
	
	public void areaoftriangle(int b,int h) {
		
		double d=0.5;
		 
		 System.out.println("area of triangle:="+b*d*h);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a breadth");
		int b=sc.nextInt();
		
		System.out.println("Enter a height");
		int h=sc.nextInt();
		
		Triangle t=new Triangle();
		t.areaoftriangle(b,h);

	}

}
