package day34Collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Example {

	public static void main(String[] args) {
		
		List<Integer>list=Arrays.asList(12,5,-6,90,76,16,40,99,61,52);
		
		System.out.println(list);
		
		Integer max=Collections.max(list);
		System.out.println(max);
		
		Integer min=Collections.min(list);
		System.out.println(min);
		
		Collections.sort(list);
		System.out.println(list);
		
		Collections.reverse(list);
		System.out.println(list);

	}
	

}
