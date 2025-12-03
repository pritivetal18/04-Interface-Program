package day10;

import java.util.Scanner;

public class Product {
	private int id;
	private String name;
	private String brand;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	public static void main(String[] args) {
		Product p=new Product();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a id");
		int id=sc.nextInt();
		p.setId(id);
		
		System.out.println();
		
		
		
		
		
		
		
		
		
		

	}
}
