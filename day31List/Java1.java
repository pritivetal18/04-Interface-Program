package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java1 {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		l.add(20);
		l.add(45);
		l.add(32);
		l.add(27);
		l.add(63);
		
		System.out.println(l);
		
		for(int x:l) {
			System.out.println(x);
		}

	}

}
