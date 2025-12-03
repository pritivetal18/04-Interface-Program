package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test4 {
public static void main(String[] args) {
		
		Example4 e1=new Example4(1,"Parleg",10);
		Example4 e2=new Example4(2,"Good day",20);
		Example4 e3=new Example4(3,"Gim Gam",15);
		
		Set<Example4>s=new TreeSet<>();
		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		for(Example4 em:s) {
			System.out.println(em+"\n");
		}

	}


}
