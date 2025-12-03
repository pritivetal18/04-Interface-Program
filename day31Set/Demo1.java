package day31Set;

import java.util.Set;
import java.util.TreeSet;

public class Demo1 {

	public static void main(String[] args) {
		
		Set<Integer> s=new TreeSet<>();
		s.add(10);
		s.add(5);
		s.add(8);
		s.add(2);
		s.add(6);
		
		System.out.println(s);
		
		Set<String> s1=new TreeSet<>();
		s1.add("bbb");
		s1.add("aaa");
		s1.add("ddd");
		s1.add("ccc");
		
		System.out.println(s1);
		
		

	}

}
