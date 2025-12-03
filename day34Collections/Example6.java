package day34Collections;

import java.util.ArrayList;
import java.util.HashSet;

public class Example6 {

	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        list.add("Apple");
        list.add("Mango");
        list.add("Banana");

        System.out.println("Original ArrayList: " + list);

        // Convert ArrayList to HashSet (removes duplicates)
        HashSet<String> set = new HashSet<>(list);

        // Convert back to ArrayList if needed
        ArrayList<String> uniqueList = new ArrayList<>(set);

        System.out.println("ArrayList after removing duplicates: " + uniqueList);
    }


	}


