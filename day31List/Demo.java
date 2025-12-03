package day31List;

import java.util.ArrayList;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		
		List<String>s=new ArrayList<>();
		
		s.add("Pink");
		s.add("Red");
		s.add("Yellow");
		s.add("Black");
		s.add("Orange");
		
		System.out.println(s);
		
		for(String x:s);{
			
			s.add(0," Pink");
			s.add(4,"Orange");
			System.out.println(s);
		}

	}

}
