package day32Comparable;

public class Student implements Comparable<Student>{
	
	private int rollno;
	private String name;
	
	public int getRollno() {
		return rollno;
	}
	
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int compareTo(Student st) {
		
		return this.rollno-st.rollno;
	  //  return this .name.compareTo(st.name); 
	}

}
