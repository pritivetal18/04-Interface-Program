package day31List;

import java.util.ArrayList;
import java.util.List;

public class Java9 {

	public static void main(String[] args) {
		
		List<String>mh=new ArrayList<>();
		mh.add("Pune");
		mh.add("Mumbai");
		mh.add("Goa");
		
		List<String>jh=new ArrayList<>();
		jh.add("Barshi");
		jh.add("Solapur");
		jh.add("Paranda");
		
		List<List<String>>india=new ArrayList<>();
		india.add(mh);
		india.add(jh);
		
       india.forEach(list->list.forEach((x)->System.out.println(x)));
		}

	}


