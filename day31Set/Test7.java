package day31Set;

import java.util.HashSet;
import java.util.Set;

public class Test7 {

	public static void main(String[] args) {
	
			Set<Integer>al=new HashSet<>();
			al.add(20);
			al.add(30);
			al.add(40);
			al.add(50);
			al.add(20);
			al.add(60);
			al.add(10);
				
			int count=0;
			
			for(int x:al) {
				count++;	
				System.out.println(x);
				
			}
			System.out.println("Numbers are="+al);
			System.out.println("Count="+count);
			
			
	 
		}


	}


