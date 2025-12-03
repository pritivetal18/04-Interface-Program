package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java10 {

	public static void main(String[] args) {
		
		List<Integer>ml =new ArrayList<>();
		ml.add(10);
		ml.add(20);
		ml.add(45);
		ml.add(69);
		
		ml.forEach((x)->System.out.println(x));
		
		ml.clear();
		
		System.out.println(ml.isEmpty());

	}

}
