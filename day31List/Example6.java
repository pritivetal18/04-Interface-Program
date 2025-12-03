package day31List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Example6 {

	public static void main(String[] args) {
		
		List<Integer>s=new ArrayList<>();
		 s.add(4);
		 s.add(5);
		 s.add(9);
		 s.add(3);
		 
		Collections.reverse(s);
		 
		 System.out.println(s);
	}

}
