package day12;

import java.util.Scanner;

public class PalindromeNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to check wether number is palindrome or not=");
		int num=sc.nextInt();
		
		int temp=num;
		int rev=0;
		while(num!=0) {
			
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		if(temp==rev)
		System.out.println("Number is palindrome="+temp);
		else
			System.out.println("Number is not palindrome="+temp);

	}

}
