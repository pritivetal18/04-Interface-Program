package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test2 {

	public static void main(String[] args) {
		
		Example2 e1=new Example2(11,"Priti",50000.0);
		Example2 e2=new Example2(12,"Sujit",40000.0);
		Example2 e3=new Example2(13,"Ajay",70000.0);
		
		Set<Example2>s=new TreeSet<>();
		
		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		for(Example2 em:s) {
			System.out.println(em+"\n");
		}


	}
	}


