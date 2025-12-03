package day15array;

public class Smallernum {

	public static void main(String[] args) {

	int arr[] = {34,56,72,24,67};
		int num = arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<num) {
				num=arr[i];
				
			}
		}
		System.out.println("Smaller number is="+num);


	}

}
