package day15array;

public class Armstrongnum {
	public static void main(String[] args) {
		int numbers[]= {123,145,153,189};
		
		for(int i=0;i<numbers.length;i++) {
			int num=numbers[i];
			int original=num;
			
		    int store=0;
		
          while(num!=0) {
			 int rem=num%10;
			 store =store+rem*rem*rem;
			 num=num/10;
		 }
		 if(store==original)
			 System.out.println("number is armstrong="+original);
		 else
			 System.out.println("Number is not armstrong="+original);

	}

		

	}
}


