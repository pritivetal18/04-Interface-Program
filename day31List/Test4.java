package day31List;

import java.util.ArrayList;
import java.util.List;

public class Test4 {

	public static void main(String[] args) {
		
		List<Integer>l=new ArrayList<>();
		l.add(10);
		l.add(5);
		l.add("bcd");
		System.out.println(l);
		
		int x=l.get(0);
		
		 String s = l.get(1);//compile time exception
		

	}

}
