package day32withoutgeneric;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo2 {

	public static void main(String[] args) {
		
		List al=new ArrayList<>();
		al.add("Priti");
		al.add(40);
		al.add("Sujit");
		al.add(50);
		al.add(65);
		al.add("Mahi");
		
		System.out.println(al);
		
		 Iterator itr=al.iterator()
		while(itr.hasNext()) {
		Object obj=itr.next();
			
			if(obj instanceof Integer) {
			int x=(int)obj;
			System.out.println(x);
			}
			else if(obj instanceof String) {
				String s=(String)obj;
				System.out.println(s);
			}
		}

	}

}
