package day34Collections;

public class Example5 {
	
	private int id;
	private String name;
	int marks;
	
	public Example5(int id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	public void display() {
		System.out.println("ID=" + id + ", Name=" + name + " , Marks=" + marks);
	}


}
