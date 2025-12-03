package day31List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Java8 {

	public static void main(String[] args) {
		
		List<String> emp=new ArrayList<>();
		emp.add("Priti");
		emp.add("Neha");
		emp.add("Sagar");
		emp.add("Mrunal");
		
		
		
		Iterator<String> iterator=emp.iterator();//use iterator method
		 
		while(iterator.hasNext()) { //use hasNext method
			
			String name=iterator.next();//use next method
			
			System.out.println(name);
		}

	}

}
