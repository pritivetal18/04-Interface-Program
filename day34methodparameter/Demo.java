package day34methodparameter;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		List<Integer>list= Arrays.asList(10,20,30,40,50);
		
		System.out.println("Using enhanced for loop");
		
		for(int x:list) {
			System.out.println(x);
		}
        
		System.out.println("Using iterator");
		
		Iterator <Integer>itr=list.iterator();
		while(itr.hasNext()) {
			int x=itr.next();
			System.out.println(x);
		}
		System.out.println("Using for each method lambda expression");
		list.forEach(x->System.out.println(x));
		
		System.out.println("Using for each method method reference");
		list.forEach(System.out::println);
	}

}
