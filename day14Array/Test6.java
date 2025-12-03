package day14Array;

public class Test6 {
	public int []getarray(){
		int arr[]= {10,20,30,40};
		return arr;
	}

	public static void main(String[] args) {
		Test6 t=new Test6();
		int arr[]=t.getarray();
		System.out.println("Inside main method ");
		
		for(int x: arr) {
			System.out.println(x);
		}
		

	}

}
