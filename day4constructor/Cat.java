package day4constructor;

public class Cat {
	 public String name;
     public int age;
     
     public Cat() {
    	 name="Unknown";
    	 age=0; 
     }
     public void display() {
    	 System.out.println("Name is=:"+name);
    	 System.out.println("Age is=:"+age);
     }
     
	public static void main(String[] args) {
		Cat c=new Cat();
		c.display();
		
		
		

	}

}
