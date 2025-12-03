package day34Collections;

import java.util.ArrayList;

public class Example1 {

	public static void main(String[] args) {
		
		ArrayList<Integer>al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(40);
		al.add(30);
		al.add(40);
		al.add(60);
		al.add(70);
		al.add(45);
		al.add(15);
		al.add(56);
		System.out.println(al);
		
		al.add(78);
		System.out.println(al);
		
		al.remove(3);
		System.out.println(al);
		
		
		al.forEach(x->System.out.println(x));

	}

}
