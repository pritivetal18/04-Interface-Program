package day31List;

import java.util.ArrayList;
import java.util.List;

public class Example1 {

	public static void main(String[] args) {
		
		List<Integer> element=new ArrayList<>();
		  element.add(10);
		  element.add(15);
		  element.add(20);
		  element.add(25);
		  element.add(30);
		  
		  System.out.println(element);
		  
		  for(int x:element) {
			  
			  System.out.println(x);
		  }
		 
		

	}

}
