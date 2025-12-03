package day6;

public class Product {
	
	int pid;
	String pname;
	String color;
	int price;
	String brand;
	
	public void pr() {
		System.out.println("pid="+pid);
		System.out.println("pname="+pname);
		System.out.println("color="+color);
		System.out.println("price="+price);
		System.out.println("brand="+brand);
	}

	public static void main(String[] args) {
		Product p=new Product();
		p.pid=4;
		p.pname="lipstick";
		p.color="baby pink";
		p.price=500;
		p.brand="maybellyn";
		
		p.pr();
		
		
		

	}

}
