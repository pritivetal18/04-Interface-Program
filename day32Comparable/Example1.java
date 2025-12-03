package day32Comparable;

public class Example1 implements Comparable<Example1> {
	
	private int rollno;
	private String name;
	private double marks;
	
	public Example1(int rollno, String name, double marks) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}
	
	@Override
	public String toString() {
		return "Example1 [rollno=" + rollno + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Example1 ex) {	
		System.out.println(ex.rollno +" - "+ this.rollno);
		return  this.rollno-ex.rollno ;
	}



	}


