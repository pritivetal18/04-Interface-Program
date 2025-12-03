package day31Set;

import java.util.HashSet;
import java.util.Set;

public class Test5 {

	public static void main(String[] args) {
		
		Set<Integer>al=new HashSet<>();
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(20);
		al.add(60);
		al.add(10);
		System.out.println(al);
		
		for(int x:al) {
			System.out.println(x);
		}
 
	}

}
