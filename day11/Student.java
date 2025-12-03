package day11;

import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     
     System.out.println("Enter a marks for Marathi");
     float marathi=sc.nextInt();
     
     System.out.println("Enter a marks for Hindi");
     float hindi=sc.nextInt();
     
     System.out.println("Enter a marks for English");
     float english=sc.nextInt();
     
     System.out.println("Enter a marks for social science ");
     float socialscience=sc.nextInt();
     
     System.out.println("Enter a marks for maths");
     float maths=sc.nextInt();
     
     float totalmarks = marathi + hindi + english +socialscience  +maths;
     
     float percentage=(totalmarks/500)*100;
     
     String grade;
     if(percentage>=90) {
    	 grade="A+";
     }
     else if(percentage>=80) {
    	 grade="A";
     }
     else if(percentage>=70) {
    	 grade="B+";
     }
     else if(percentage>=60) {
    	 grade="B";
     }
     else if(percentage>=50) {
    	 grade="C";
     }
     else if(percentage>=35) {
    	 grade="D";
     }
     else {
    	 grade="F(fail)";
     }
     System.out.println("result");
     System.out.println("Totalmarks="+totalmarks+ "/500");
     System.out.println("percentage=" + percentage);
     System.out.println("grade ="+grade);
     
     
   

	}

}
