package day34Collections;

import java.util.ArrayList;
import java.util.Collections;

public class Example4 {

	public static void main(String[] args) {
		
		ArrayList<String>names=new ArrayList<>();
		names.add("Arav");
		names.add("Bhargavi");
		names.add("Priti");
		names.add("Sujit");
		names.add("Neha");
		
		System.out.println(names);
		
		System.out.println("Ascending order=");
		Collections.sort(names);
		System.out.println(names);
		
		System.out.println("Descending order=S");
		Collections.reverse(names);
		System.out.println(names);

	}

}
