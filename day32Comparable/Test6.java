package day32Comparable;

import java.util.Set;
import java.util.TreeSet;

public class Test6 {

	public static void main(String[] args) {
		
		Example6 e1=new Example6();
		 e1.setName("Barshi");
		 e1.setState("Maharashtra");
		 e1.setPopulation(40000);
         
		 Example6 e2=new Example6();
		 e2.setName("Surat");
		 e2.setState("Gujrat");
		 e2.setPopulation(20000);
		 
          Set<Example6>s=new TreeSet<>();
		 
		 s.add(e1);
		 s.add(e2);
		 
		 
		 for (Example6 x:s) {
			 System.out.println(x.getName());
			 System.out.println(x.getState());
			 System.out.println(x.getPopulation());
			 
		 }
	}
	}


