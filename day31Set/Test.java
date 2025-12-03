package day31Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Test {

	public static void main(String[] args) {
		
		Set<Integer>al=new HashSet<>();//Remove duplicate element
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(20);
		al.add(50);
		
		System.out.println(al);
		
		System.out.println("Using iterator");
		
		Iterator<Integer> itr=al.iterator();
		while(itr.hasNext()) {
			int x= itr.next();
			System.out.println(x);
		}
        System.out.println("Using enchanced for loop");
        for(int x:al) {
        	System.out.println(x);
        }
        System.out.println("Using for each method");
        al.forEach(x->System.out.println(x));
        
         System.out.println("Using method reference");
         al.forEach(System.out::println);
	}

}
