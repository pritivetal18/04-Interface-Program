package day14Array;

public class OddNum {

	public static void main(String[] args) {
		int[] arr=new int[100/2];
		int count=0;
		for(int i=0;i<100;i++) {

			if(i%2==1) {
				arr[count]=i;
				count++;

			}
		}

		for(int x: arr) {
			System.out.println(x);
		}
		
	}

}



