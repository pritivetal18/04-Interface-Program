package day12;

import java.util.Scanner;

public class ArmstrongNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		
		System.out.println("Enter the number to see wether number is armstrong or not=");
		int num=sc.nextInt();
		
		int temp=num;
		int store=0;
		
          while(num!=0) {
			 int rem=num%10;
			 store =store+rem*rem*rem;
			 num=num/10;
		 }
		 if(store==temp)
			 System.out.println("number is armstrong="+temp);
		 else
			 System.out.println("Number is not armstrong="+temp);

	}

}
