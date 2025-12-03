package day14Array;

public class Table {

	public static void main(String[] args) {
		
		int []arr = {2,4,6,8,10}; 
		
		for(int i=0;i<arr.length;i++) {
			System.out.println("Table of="+arr[i]);
		
			for(int j=1;j<=10;j++) {
				System.out.println(arr[i] +"*" +j +"= " +(arr[i]*j ));		
			}
			System.out.println( );
		}
			
		}

	}


