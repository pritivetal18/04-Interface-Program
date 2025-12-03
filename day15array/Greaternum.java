package day15array;

public class Greaternum {

	public static void main(String[] args) {
		
		int arr[]= {20,30,54,63,33,56};
		 int num=arr[0];
		 
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>num) {
				num=arr[i];
			}			
		}
		System.out.println("Greater number is="+num);	
	}
}
