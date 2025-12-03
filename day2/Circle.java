package day2;

import java.util.Scanner;

public class Circle {

	
	public void areaofcircle(double d ) {
		
		double pi=3.14;
		System.out.println("The area of circle is"+(pi*d*d));
		 	
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the radius=");
		double radius=sc.nextDouble();
				
	    Circle c=new Circle();
	    
        c.areaofcircle(radius);
        

	}

}
