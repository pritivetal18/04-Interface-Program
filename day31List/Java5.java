package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java5 {

	public static void main(String[] args) {
		
		List<String>al=new ArrayList<>();
		al.add("Apple");
		al.add("Watermelon");
		al.add("Papaya");
		al.add("Mango");
		
		
		System.out.println(al);
		
	   String x=al.get(3);
	   
	   System.out.println(x);
	   
	   al.set(2, "Mango");
	   System.out.println(al);

	}

}
