package day29CollectionFramework;

import java.util.List;
import java.util.ArrayList;

public class Demo {

	public static void main(String[] args) {
		
		List<Integer>l=new ArrayList<>();
		     l.add(5);
		     l.add(15);
		     l.add(10);
		     l.add(5);
		     System.out.println(l);
		     
		     //for(int x: l) { //forEach Loop
		    //	 System.out.println(x);
		     
           int x=l.get(1);  // get random number ,put index position start from zero
           System.out.println(x);
	
	}

}
