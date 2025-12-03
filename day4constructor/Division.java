package day4constructor;

public class Division {
	
	int p;
	int q;
	
	public Division(int p,int q) {
		this.p=p;
		this.q=q;
	}
	public void div() {
		int r=p/q;
		System.out.println(r);
	}

	public static void main(String[] args) {
		Division d=new Division(98,34);
		d.div();
		
		Division d1=new Division(34,6);
		d1.div();

	}

}
