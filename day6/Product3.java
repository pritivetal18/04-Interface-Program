package day6;

import java.util.Scanner;

public class Product3 {
	int pid;
	String pname;
	String color;
	String brand;
	int price;
	
	public Product3(int pid,String pname,String color,String brand, int price) {
		this.pid=pid;
		this.pname=pname;
		this.color=color;
		this.brand=brand;
		this.price=price;
	}
	public void pr() {
		System.out.println("pid="+pid);
		System.out.println("pname="+pname);
		System.out.println("color="+color);
		System.out.println("brand="+brand);
		System.out.println("price="+price);

	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a pid");
		int id=sc.nextInt();
		
		System.out.println("enter a pname ");
		String s=sc.next();
		
		System.out.println("enter a color");
		String r=sc.next();
		
		System.out.println("enter a brand");
		String t=sc.next();
		
		System.out.println("enter a price");
		int y=sc.nextInt();
		
		Product3 p=new Product3(id,s,r,t,y);
		p.pr();
		

	}

}
