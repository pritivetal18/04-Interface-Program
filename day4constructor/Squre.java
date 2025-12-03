package day4constructor;

public class Squre {
	int q;
	int r;
	public Squre(int q,int r) {
		this.q=q;
		this.r=r;
	}
	public void area() {
	int t=q*r;
	 System.out.println(t);

	}		
	
	public static void main(String[] args) {
		Squre s=new Squre(7,8);
				s.area();
		

	}

}
