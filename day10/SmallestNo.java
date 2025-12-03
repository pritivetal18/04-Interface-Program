package day10;

public class SmallestNo {
	
	public void findsmallestnumber() {
		
		
	}

	public static void main(String[] args) {
		int num1=25;
		int num2=37;
		int num3=29;
	if(num1<num2 && num1<num3) {
		System.out.println("smallest number is="+num1);
	}
	if(num2<num1 && num2<num3)	{
		System.out.println("samllest number is="+num2);
	}
	if(num3<num1 && num3<num2) {
		System.out.println("smallest number is"+num3);
	}
	
	SmallestNo s=new SmallestNo();
	s.findsmallestnumber();
		}
        
	}


