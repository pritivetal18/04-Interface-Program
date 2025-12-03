package day32withoutgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo05 {

	public static void main(String[] args) {
		
		List s=new ArrayList<>();
        
		s.add("XYZ");
		s.add("PQR");
		s.add(30);
		s.add(60);
		s.add(70);
		s.add("QWE");       
		
		System.out.println(s);
		
		Iterator itr =s.iterator();
		while(itr.hasNext()) {
		Object obj=itr.next();
			
			if(obj instanceof Integer) {
			int x=(int)obj;
			System.out.println(x);
			}
			else if(obj instanceof String) {
			String str=(String) obj;
			System.out.println(str);
			}
		}
	}

}
