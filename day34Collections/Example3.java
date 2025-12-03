package day34Collections;

import java.util.HashMap;

public class Example3 {

	public static void main(String[] args) {
		
		HashMap<Integer,String>student=new HashMap<>();
		student.put(1, "John");
		student.put(2, "David");
		student.put(3, "Jane");
		student.put(4, "Imaran");
		
		for(Integer roll:student.keySet()) {
			
			System.out.println("Rollno=" + roll + ", Name=" + student.get(roll));
		}
		
		// Search for a student by roll number
        int searchRoll = 2;
        
        if (student.containsKey(searchRoll)) {
        	
            System.out.println("Found= " + student.get(searchRoll));
        }
        else {
        	
            System.out.println("Not found");
        }
    }

	}


