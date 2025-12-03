package day31List;

import java.util.LinkedList;

public class Example4 {

	public static void main(String[] args) {
		
		LinkedList<String> al=new LinkedList<>();
		 al.add("John");
		 al.add("Bebo");

	    System.out.println("original list="+al);
	    
	    al.addFirst("zara");
	    System.out.println("AddFirst= "+al);
	    
	    al.addLast("seso");
	    System.out.println("AddLast="+al);
	    
	    al.removeFirst();
	    System.out.println("RemoveFirst="+al);
	    
	    al.removeLast();
	    System.out.println("RemoveLast="+al); 

	}

}
