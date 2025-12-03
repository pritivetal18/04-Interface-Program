package day14Array;

import java.util.Scanner;

public class Test3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of element you want to insert =");
		int num=sc.nextInt();
		
		int arr[]=new int[num];
		for(int i=0;i<num;i++) {
			System.out.println("Enter the element of position= "+i);
			int element=sc.nextInt();
			arr[i]=element;
			
		}
		 System.out.println();
		System.out.println("Getting element = ");
		for(int x : arr) {
			System.out.println(x);
		}
		
		

	}

}
