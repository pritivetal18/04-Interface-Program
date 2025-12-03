package day36exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class Example8 {
	
//8....Write a program where a method reads a file and throws IOException.Handle it in the 
		//calling method using throws keyword. 
		
		
		 static void readfile() throws IOException{
			
			FileReader fr=new FileReader("test.txt");
			
			int ch;
	        // Read characters one by one until end of file (-1)

			while((ch= fr.read())!=-1) {
				
				System.out.println((char) ch);
			}
		}
	
	  public static void main(String[] args) throws IOException {
		  readfile();
	}

  }
