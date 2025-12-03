package day33withgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo02 {

	public static void main(String[] args) {
     
		List<String>al=new ArrayList<>();
		al.add("Banana");
		al.add("Apple");
		al.add("Papaya");
		al.add("Watermelon");
		
		System.out.println(al);
		
		//for(String ele:al) {
			
			//System.out.println(ele);
		//}
		Iterator<String> itr = al.iterator();
		while(itr.hasNext()) {
			String s1 = itr.next();
		    System.out.println(s1);
		}

	}

}
