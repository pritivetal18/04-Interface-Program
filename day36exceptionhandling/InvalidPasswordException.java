package day36exceptionhandling;

public class InvalidPasswordException extends Exception{
//.....11.Create a custom exception InvalidPasswordException that is thrown if the entered password length 
	//is less than 8 characters. Demonstrate it in a program. 
		
	public InvalidPasswordException(String msg) {
		super(msg);
	}

}
