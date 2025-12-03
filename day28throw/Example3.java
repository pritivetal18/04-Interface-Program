package day28throw;

public class Example3 extends Exception{
	
	public int Example3Exception(int numerator,int denominator ) {
		if( denominator==0) {
			throw new ArithmeticException("Division by zero is not allowed");
		}
		
			return numerator/denominator;
			
			}
		}




