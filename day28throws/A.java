package day28throws;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class A {

	public void m1()throws FileNotFoundException{
		System.out.println("Method Calling");
		
		FileReader fr=new FileReader("abc.txt");	
	}
	public void m2()throws FileNotFoundException{
		 m1();
		
	}
	public static void main(String[] args) {
		A a=new A();
		try {
			a.m2();
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}

}
