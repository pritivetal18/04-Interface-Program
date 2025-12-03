package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test1 {

	public static void main(String[] args) {
		
		Example1 e1=new Example1(1,"Priti",89.4);
		Example1 e2=new Example1(2,"Pranali",75.3);
		Example1 e3=new Example1(3,"Mahesh",70.0);
		
		Set<Example1>s=new TreeSet<>();
		
		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		for(Example1 em:s) {
			System.out.println(em+"\n");
		}


	}

}
