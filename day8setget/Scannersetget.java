package day8setget;

import java.util.Scanner;

public class Scannersetget {
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
		
	}
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Scannersetget s=new Scannersetget();
		
		System.out.println("Enter your name");
		String name=sc.next();
		s.setName(name);
		
		System.out.println("Enter your age");
		int age=sc.nextInt();
		s.setAge(age);
		
		System.out.println("name"+s.getName());
		System.out.println("age"+s.getAge());
	}

}
