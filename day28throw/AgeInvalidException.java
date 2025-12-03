package day28throw;

public class AgeInvalidException extends Exception {
	public AgeInvalidException(String msg) {
		super(msg);
	}
	public AgeInvalidException() {
		System.out.println("throw ");
	}

}
