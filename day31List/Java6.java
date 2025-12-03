package day31List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Java6 {

	public static void main(String[] args) {
		
		List<Integer>sm=new ArrayList<>();
		sm.add(34);
		sm.add(57);
		sm.add(16);
		sm.add(84);
		sm.add(96);
		
		System.out.println(sm);
		
		Collections.sort(sm);
		
		System.out.println(sm);
	
	}

}
