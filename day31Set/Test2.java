package day31Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Test2 {

	public static void main(String[] args) {
		
	   List<Integer>list=Arrays.asList(10,20,30,60,40,30,90,20,50);
		
	   Set<Integer>pk=new HashSet<>(list);
		
		System.out.println("HashSet="+pk);
		
		Set<Integer>lm=new LinkedHashSet<>(list);
		
		System.out.println("LinkedHashSet="+lm);
		
         Set<Integer>xy=new TreeSet<>(list);
         
         System.out.println("TreeSet="+xy);
		

	}

}
