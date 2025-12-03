package day31List;

import java.util.List;
import java.util.ArrayList;

public class Test2{


	public static void main(String[] args) {
		
		List<String>mh=new ArrayList<>();
		mh.add("Pune");
		mh.add("Nagpur");
		mh.add("Mumbai");
		
		List<String>jh=new ArrayList<>();
		jh.add("Ranchi");
		jh.add("Mathura");
		
		List<List <String>>india=new ArrayList<>();
		india.add(mh);
		india.add(jh);
		
		//india.forEach(list->list.forEach((x)->System.out.println(x)));//lambda Expression
		
		//india.forEach(list->list.forEach(System.out::println));//method reference

	    for (List<String>list:india){
	    	 
			System.out.println(list);
	    	 
	    	 for(String city : list) {
	    		 
	    		 System.out.println(city);
	    	 }
	    	 
	     }
	}
}
