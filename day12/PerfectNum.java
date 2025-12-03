package day12;

import java.util.Scanner;

public class PerfectNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number wether it is perfect or not=");
	    int num=sc.nextInt();
		int store=0;
		
		for(int i=1; i<num; i++)
		{
			if(num%i==0)
			{
				store=store+i;
				System.out.println(i);
			}
		}
		if(num==store)
		System.out.println(num+" is Perfect Number ");
		else
			System.out.println(num+" is Not Perfect Number ");
	}


	}


