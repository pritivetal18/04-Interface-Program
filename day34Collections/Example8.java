package day34Collections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Example8 {

public static void main(String[] args) {
	
//2.. Employee Salary System: Create a HashMap where key = employee ID and value = salary. Display all employees with salaries.
//Find the highest and lowest salary using Collections.max()and Collections.min().
      
		
	        HashMap<Integer, Double> salaries = new HashMap<>();

	        // Add employees (ID, Salary)....
	        salaries.put(101, 55000.0);
	        salaries.put(102, 72000.0);
	        salaries.put(103, 48000.0);
	        salaries.put(104, 89000.0);
	        salaries.put(105, 61000.0);

	        // Display all employees...
	        System.out.println("Employee Salaries:");
	        for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
	            System.out.println("ID: " + entry.getKey() + "  Salary: " + entry.getValue());
	        }

	        // Find highest and lowest salary...
	        double maxSalary = Collections.max(salaries.values());
	        double minSalary = Collections.min(salaries.values());

	        System.out.println("\nHighest Salary: " + maxSalary);
	        System.out.println("Lowest Salary: " + minSalary);

	}

}
