package day34Collections;

import java.util.HashSet;
import java.util.Set;

public class Example2 {

	public static void main(String[] args) {

		Set<String>list=new HashSet<>();
		list.add("A");
		list.add("B");
		list.add("Z");
		list.add("V");
		list.add("P");
		list.add("S");
		
		System.out.println(list);
		
		Set<String>list1=new HashSet<>();
		list1.add("X");
		list1.add("R");
		list1.add("H");
		list1.add("P");
		list1.add("Z");
		list1.add("A");
		
		System.out.println(list1);
		
		//union
		Set<String>union=new HashSet<>(list);
		union.addAll(list1);
		System.out.println("Union="+union);
		
		//retainAll
		Set<String>intersection=new HashSet<>(list);
		intersection.retainAll(list1);
		System.out.println("Intersection="+intersection);
		
		//removeAll
		Set<String>remove=new HashSet<>(list);
		remove.remove(list1);
		System.out.println("remove"+remove);
		

	}

}
