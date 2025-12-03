package day15array;

public class Primearray {

	public static void main(String[] args) {
		int arr[]= {3,9,12,15,17,20};
		
		for(int i=0;i<arr.length;i++) {
		int num=arr[i];
		int count=0;
		
		for(int j=1;j<=num;j++) {
			
			if(num%j==0) {
				count++;				
			}
		}
        if(count==2) 
        	System.out.println("Number is prime ="+num);
        	else 
        	System.out.println("Number is non prime="+num);
        }
	}

}

