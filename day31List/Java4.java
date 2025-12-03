package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java4 {

	public static void main(String[] args) {
		
		List<String> m=new ArrayList<>();
		m.add("India");
		m.add("kanada");
		m.add("Germany");
		m.add("Brazil");
		m.add("USA");
		
		System.out.println(m);
		
		if(m.contains("India")) {
			System.out.println("India is in list of m");
		}
		else {
			System.out.println("India is not in list of m");
		}


	}

}
