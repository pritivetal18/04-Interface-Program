package day12;

import java.util.Scanner;

public class Armstrongrevision {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter the Armstrong number see this armstrong or not");
		int num=sc.nextInt();

		int temp=num;
		int store=0;
		
		while(num!=0) {
			
			int rem= num%10;
			store =store+rem*rem*rem;
			num=num/10;
		}
		if(temp==store) {
			System.out.println("Number is armstrong ="+temp);
		}
		else {
			System.out.println("Number is not armstrong="+temp);
		}

	}

}
