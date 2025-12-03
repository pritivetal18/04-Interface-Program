package day31Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Test4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the 5 elements");
		
		Set<String>al=new HashSet<>();
		
		for(int i=0;i<5;i++) {
			System.out.println("Enter String=" +(i+1));
			al.add(sc.next());

		}
		
		for(String fruits:al) {
			System.out.println(fruits);
		}
		
		

	}

}
