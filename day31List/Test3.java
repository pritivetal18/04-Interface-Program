package day31List;

import java.util.ArrayList;
import java.util.List;

public class Test3 {

	public static void main(String[] args) {
		
		List s=new ArrayList();
		s.add(10);
		s.add(5);
		s.add("abc");
		s.add(20);
		System.out.println(s);
		
		int x=(int) s.get(0);
		
		String s1=(String)s.get(1);//Runtime class cast Exception
		
		
		

	}

}
