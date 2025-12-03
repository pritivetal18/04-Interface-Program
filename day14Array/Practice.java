package day14Array;

public class Practice {
	
	public static void main(String[] args) {
		int[]num= {1,5,8,6,7,2,9,10};
		
		System.out.println("Even num is=");
		for(int i=0;i<num.length;i++) {
			
			if(num[i]%2==0) {
	    System.out.println(num[i]);
		}
	}
		System.out.println("Odd num is=");
		for(int i=0;i<num.length;i++) {
			if(num[i]%2!=0) {
				System.out.println(num[i]);
				

			}
		}
 
     }
}

