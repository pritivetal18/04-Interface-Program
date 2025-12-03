package day32withoutgeneric;

import java.util.ArrayList;
import java.util.List;

public class Demo01 {

	public static void main(String[] args) {
		List al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(20);
		al.add(50);
		
		System.out.println(al);
		
		int x=(int) al.get(3);
		
		System.out.println(x);

	}

}
