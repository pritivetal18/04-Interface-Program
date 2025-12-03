package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test5 {

	public static void main(String[] args) {
		
		Example5 e1=new Example5("Toyota","Corola",2003); 
		Example5 e2=new Example5("BMW","3 Series",1980); 
		Example5 e3=new Example5("Audi","A4",1990);
		
		Set<Example5>s=new TreeSet<>();
		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		for(Example5 e:s) {
			System.out.println(e);
		}

	}

}
