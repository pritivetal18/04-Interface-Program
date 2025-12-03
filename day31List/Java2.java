package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java2 {

	public static void main(String[] args) {
		
		List<String>s=new ArrayList<>();
		s.add("Apple");
		s.add("Watermelon");
		s.add("Grapes");
		s.add("Papaya");
		s.add("Chiku");
		
		System.out.println(s);
		
		s.add(2," Pineapple");
		System.out.println(s);

	}

}
