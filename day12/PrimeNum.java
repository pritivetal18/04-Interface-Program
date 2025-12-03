package day12;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter a number to find out wether it is prime or not");
		int num=sc.nextInt();
		int count=0;
		
		for(int i=1 ; i<=num ; i++) {
			if(num%i==0) {
				count++;
			}
		}
		
        if (count==2)
        	System.out.println("number is prime = "+num);
        else
        	System.out.println("number is not prime = "+num);
	}

}
