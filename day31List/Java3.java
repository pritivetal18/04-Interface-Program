package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java3 {

	public static void main(String[] args) {
		List<String>p=new ArrayList<>();
		p.add("Pink");
		p.add("Blue");
		p.add("Yellow");
		p.add("Red");
		p.add("Black");
		
		System.out.println(p);
		
		p.remove(1);
		System.out.println(p);

	}

}
