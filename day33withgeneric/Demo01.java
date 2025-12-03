package day33withgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo01 {

	public static void main(String[] args) {
		
		List<Integer>pk=new ArrayList<>();
		pk.add(30);
		pk.add(45);
		pk.add(80);
		pk.add(10);
		
		System.out.println(pk);
		
		//for(int x:pk) {
		//	System.out.println(x);
		//}
         
		Iterator<Integer> itr=pk.iterator();
		while(itr.hasNext()) {
			int x=itr.next();
			System.out.println(x);
		}
		
		//pk.forEach((x)->System.out.println(x));//lambda express
		
		//pk.forEach(System.out::println);//method reference
	}

}
