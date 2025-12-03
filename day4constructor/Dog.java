package day4constructor;

public class Dog {
	private String name;
	private String color;
	
	public Dog(String name,String color) {
		this.name=name;
		this.color=color;
	}
	public void display() {
		
		System.out.println("name is : "+name);
		System.out.println("color is: "+color);
	}

	public static void main(String[] args) {
		
		Dog d=new Dog("sheru","white");
	     d.display();
		

	}

}
