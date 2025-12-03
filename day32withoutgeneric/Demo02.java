package day32withoutgeneric;

import java.util.ArrayList;
import java.util.List;

public class Demo02 {

	public static void main(String[] args) {
		
		List pk=new ArrayList<>();
		pk.add(10);
		pk.add(20);
		pk.add(30);
		pk.add(40);
		pk.add(20);
		pk.add(50);
		
		for(int i=0;i<=5;i++) {
			
			int num=(int)pk.get(i);
			
			System.out.println(num);
		}

	}

}
