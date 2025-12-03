package day32withoutgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo04 {

	public static void main(String[] args) {
		
		List ab=new ArrayList<>();
		ab.add(30);
		ab.add(49);
		ab.add("PQR");
		ab.add("XYZ");
		ab.add(80);
		ab.add("ABC");
		
		System.out.println(ab);
		
		Iterator i=ab.iterator();
		while( i.hasNext()) {
			Object obj=i.next();
			
	    if(obj instanceof Integer) {
	    	
	    	int x=(int) obj;
	    	
	    	System.out.println(x);
	    }
	    else if(obj instanceof String) {
	    	
	    	String x=(String) obj;
	    	
	    	System.out.println(x);
	    }
		}
		
	}

}
