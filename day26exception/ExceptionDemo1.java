package day26exception;

public class ExceptionDemo1 {

	public static void main(String[] args) {
		System.out.println("main-start");
		int a=10;
		int x=a/0;
		System.out.println(x);
		System.out.println("main-end");

	}

}
