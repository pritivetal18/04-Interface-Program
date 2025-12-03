package day31Set;

import java.util.HashSet;
import java.util.Set;

		public class Demo {

			public static void main(String[] args) {
				
				Set<Integer>s=new HashSet<>();
				s.add(10);
				s.add(20);
				s.add(5);
				s.add(20);
				
				System.out.println(s);
				
				s.forEach((x)->System.out.println(x));
				


	}

}
