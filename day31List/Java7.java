package day31List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Java7 {

	public static void main(String[] args) {
       
		List<Integer>pk=new ArrayList<>();
		pk.add(21);
		pk.add(67);
		pk.add(53);
		pk.add(45);
		pk.add(58);
		System.out.println(pk);
		
		Collections.reverse(pk);
		
		System.out.println(pk);

	}

}
