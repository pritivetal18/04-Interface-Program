package day36exceptionhandling;

import java.util.Scanner;

public class Example9 {
	
//4.Write a program to accept age from the user. If the age is less than 18, throw an exception with the message “Not 
	//eligible to vote".
   
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age=");
		int age=sc.nextInt();
		
		try {
			
			checkAge(age);
			System.out.println("You are eligible to vote");	
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
		static void checkAge(int age) throws Exception{
			if (age<18) {
				throw new Exception("Not eligible to vote");
			}
		}
	}

