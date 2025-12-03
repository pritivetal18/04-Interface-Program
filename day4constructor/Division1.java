package day4constructor;

public class Division1 {
	
	int a;
	int b;
	public void div() {
		int c=a/b;
		System.out.println(c);		
	}
	public static void main(String[] args) {
		Division1 d=new Division1();
				d.a=40;
                d.b=20;
                d.div();
                
                Division1 d1=new Division1();
                d1.a=90;
                d1.b=7;
                d1.div();
		
		

	}

}
