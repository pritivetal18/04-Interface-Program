package day36exceptionhandling;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array=");
		int size=sc.nextInt();
		
		int[]arr=new int[size];
		
		try {
			System.out.println("Enter "+ size +" Integers");
			for(int i=0;i<size;i++) {
				
				arr[i] =sc.nextInt();
				
				if(arr[i]<0) {
				throw new NegativeNumberException("Negative number is entered");
				}
			}
			System.out.println("All numbers are non-negative");
		}
		catch(NegativeNumberException e) {
			System.out.println(e.getMessage());
		}
	}

}
