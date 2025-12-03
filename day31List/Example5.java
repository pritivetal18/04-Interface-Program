package day31List;

import java.util.Set;
import java.util.TreeSet;

	public class Example5 {

		public static void main(String[] args) {
	    
			Set<String> s=new TreeSet<>();
			  s.add("ccc");
			  s.add("aaa");
			  s.add("ddd");
			  s.add("bbb");
			  
			  System.out.println(s);
			  
			  s.forEach((x)->System.out.println(x));

		}

	}



