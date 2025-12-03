package day11;

import java.util.Scanner;

public class BloodDonation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age=sc.nextInt();

		if(age>=18) {
			System.out.println("Enter the HB count");
	        float hb=sc.nextFloat();
		
	     if(hb>=13.5) {
	    	 System.out.println("Congrats..You are eligble for blood donation");	 
	     }
	     else {
	    	
	    	System.out.println("Not eligble, HB is below than 13.5");
	     }
	     }
	     else {
	    	 System.out.println("Not eligble , Age is below than 18");
	     }
		}
	}	

	


