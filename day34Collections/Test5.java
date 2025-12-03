package day34Collections;

import java.util.ArrayList;

public class Test5 {

	public static void main(String[] args) {
		
		ArrayList<Example5>student=new ArrayList<>();
		student.add(new Example5(101,"Bob",75));
		student.add(new Example5(102,"John",89));
		student.add(new Example5(103,"David",45));
		student.add(new Example5(104,"Jane",60));
		student.add(new Example5(105,"Jacky",50));
		student.add(new Example5(106,"Iran",78));
		
		System.out.println("Students who scored more than 60 marks");
		
		for(Example5 ex:student) {
			
			if(ex.marks>60) {
				
			ex.display();
				
			}
		}

	}

}
