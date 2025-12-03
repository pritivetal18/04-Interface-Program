package day31List;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Example3 {

	public static void main(String[] args) {
		
		List<Integer>element=new ArrayList<>(); 
		  element.add(14);
		  element.add(25);
		  element.add(78);
		  element.add(14);
		  element.add(68);
		  
		  Set<Integer>duplicate=new HashSet<>(element);
		  
		  
		  System.out.println("List without duplicate"+duplicate);


	}

}
