package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test3 {

	public static void main(String[] args) {
		
		Example3 e1=new Example3("The love","Jane.p.k",500);
		Example3 e2=new Example3("The king","John.k.l",200);
		Example3 e3=new Example3("The vision","David.a.b",150);
		
		Set<Example3>s=new TreeSet<>();
		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		for(Example3 em:s) {
			System.out.println(em+"\n");
		}

	}

}
