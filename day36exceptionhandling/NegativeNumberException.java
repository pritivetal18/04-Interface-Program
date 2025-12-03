package day36exceptionhandling;

public class NegativeNumberException extends Exception {

//...10.Write a program that accepts an array of integers from the user and throws a custom exception if any negative 
		//number is entered..
       public NegativeNumberException(String msg) {
    	   super(msg);
       }
	}


