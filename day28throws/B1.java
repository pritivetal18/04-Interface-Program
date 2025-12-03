package day28throws;

import java.io.FileReader;

public class B1 extends A1 {
	
	public void m1()throws Exception{
		
		FileReader fr=new FileReader("abc.txt");
		fr.read();

		

	}

}
