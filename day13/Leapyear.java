package day13;
public class Leapyear {

	public static void main(String[] args) {
     int year=2024;
     System.out.println("Check the given year is leap or not=");
     
     if((year%4==0 && year%100!=0)||(year%400==0)) {
    	 System.out.println("it is leap year="+year);   	 
     }
     else {
    	 System.out.println("it is not leap year="+year);
     }

	}

}
