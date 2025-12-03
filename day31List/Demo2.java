package day31List;

import java.util.ArrayList;
import java.util.List;

public class Demo2 {

	public static void main(String[] args) {
		
		List al=new ArrayList<>();
		al.add(5);
		al.add(15);
		al.add(25);
		al.add(35);
		al.add(45);
		al.add(55);
		al.add(65);
		
		System.out.println(al);// add(element); method[5,15,25,35,45,55,65]
		 
		al.add(1,10 ); //add(index,element); method[5,10,15,25,35,45,55,65]
		System.out.println(al);
		
		int x=(int) al.get(2);// get(index); method 
		System.out.println(x); //get[15]
		
		al.remove(3);//remove(index);[5,10,15,35,45,55,65]
		System.out.println(al);//remove 25
		
		al.set(4, "XYZ");//set(index,element);
		System.out.println(al);//set[XYZ] & remove 45
		
		int size=al.size();
		System.out.println("size of list="+size);//7 start from 1
		
		boolean flag =al.isEmpty();
		System.out.println(flag);//false
		
		al.clear();
		
		System.out.println(al.isEmpty());//true
		System.out.println(al);//gives empty set	

	}

}
