package day4constructor;

public class WithConst {
	
	int x;
	int y;
	
public WithConst(int x, int y) {
		this.x=x;
		this.y=y;
	}
	public void addition() {
		int z=x+y;
		System.out.println(z);
	}

	public static void main(String[] args) {
	
		WithConst w=new WithConst(100,400);
		w.addition();
		WithConst w1=new WithConst(600,400);
		w1.addition();
		
		

	}

}
