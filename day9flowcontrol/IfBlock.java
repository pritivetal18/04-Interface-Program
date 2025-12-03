package day9flowcontrol;

import java.util.Scanner;

public class IfBlock {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a first number");
		int num1=sc.nextInt();
		
        System.out.println("Enter a second number");
        int num2=sc.nextInt();
        
        if(num1>num2) {
        	System.out.println("Number 1 is largest number="+num1);
        	
        }
        if(num2>num1) {
        	System.out.println("Number 2 is largest number="+num2);
        	
        }
	}
	

}
