package day32withoutgeneric;

import java.util.ArrayList;
import java.util.List;

public class Demo03 {

	public static void main(String[] args) {
		List l=new ArrayList<>();
		l.add(34);
		l.add(23);
		l.add(56);
		l.add(97);
		
		for(int i=0;i<l.size();i++) {
			
			int num=(int)l.get(i);
			
			System.out.println(num);
		}

	}

}
