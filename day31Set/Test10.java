package day31Set;

import java.util.HashSet;
import java.util.Set;

public class Test10 {

	public static void main(String[] args) {
		
		int numbers[]= {23,40,45,67,98,60};
		
		
		HashSet<Integer>set=new HashSet<>();
		 boolean duplicate=false;
		 
		 
		 for (int num : numbers) {
	            if (set.contains(num)) {
	                duplicate = true;
	                break;
	            }
	            set.add(num);
	        }

	        if (duplicate) {
	            System.out.println("Duplicates found");
	        } else {
	            System.out.println("No duplicates");
	        }
	    }
}







		

	


