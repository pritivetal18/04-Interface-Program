package day31List;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {

	public static void main(String[] args) {
		
		List l =new ArrayList<>();
		l.add(20);
		l.add(25);
		l.add(30);
		l.add("ABC");
		l.add(15);
		
		System.out.println(l);
		
		l.add(50);
		System.out.println(l);
		
		l.add("PQR");
		System.out.println(l);
		
		l.add(2, 60);
		System.out.println(l);
		
		l.add(0, 10);
		System.out.println(l);
			

	}

}
