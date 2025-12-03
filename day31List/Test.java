package day31List;

import java.util.List;
import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {
		
		List<Integer> al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(5);
		
		//for(int x:al) {
			//System.out.println(x);
		 
		//al.forEach((x)->System.out.println(x)); //lambda Expression
		
		al.forEach(System.out::println); //method reference
	
		}
		

	}


