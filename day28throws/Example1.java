package day28throws;

import java.io.FileReader;
import java.io.IOException;

public class Example1 {
	public void m1()throws IOException{
		
		FileReader fr=new FileReader("abc.txt");
		System.out.println("File Reader");
	}
	public void m2()throws IOException{
		m1();
	}

	public static void main(String[] args) {
		Example1 e=new Example1();
		try {
			e.m2();
			System.out.println("Try=block");
		}
		catch(IOException i) {
			i.printStackTrace();
			System.out.println("Catch=block");
		}
		

	}

}
