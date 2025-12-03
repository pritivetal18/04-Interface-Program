package day31Set;

import java.util.HashSet;
import java.util.Set;

public class Test3 {

	public static void main(String[] args) {
		
		Set<Integer>list=new HashSet<>();
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(40);
		list.add(20);
		
		System.out.println(list);
		
		for(int x:list) {
			System.out.println(x);
		}
		

	}

}
