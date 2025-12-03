package day31List;

import java.util.ArrayList;

public class Example2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> element=new ArrayList<>();
		  
		  element.add(30);
		  element.add(40);
		  element.add(50);
		  element.add(60);
		  element.add(70);
		  
		  int max= element.get(0);//maximum element
		  for(int x:element) {
		  
		  if(x > max) {
		  max = x;
		  }
		  
		  }

		  System.out.println("maximum element="+max);
	}  

	}


