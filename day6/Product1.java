package day6;

public class Product1 {
	int pid;
	String pname;
	String color;
	int price;
	String brand;
	
	public Product1(int pid,String pname,String color,int price,String brand) {
		this.pid=pid;
		this.pname=pname;
		this.color=color;
		this.price=price;
		this.brand=brand;
	}	
	public void pr() {
		System.out.println("pid="+pid);
		System.out.println("pname="+pname);
		System.out.println("color="+color);
		System.out.println("price="+price);
		System.out.println("brand="+brand);

	}
	public static void main(String[] args) {
		Product1 p=new Product1(1,"Fortuner","black",5000000,"toyota");
		p.pr();

	}

}
