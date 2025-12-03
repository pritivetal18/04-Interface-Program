package day19This;

public class B extends A {
	public B() {
		this("abc");
		System.out.println(" No-parameterized Constructor");
	}
	public B(int i) {
		
		System.out.println("int-parameterized constructor");
	}
	public B(String s) {
		this(90);
		System.out.println("String-parameterized constructor");
	}

}
