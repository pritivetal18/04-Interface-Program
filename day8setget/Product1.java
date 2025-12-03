package day8setget;

public class Product1 {
	

	public static void main(String[] args) {
		Product p=new Product();
		p.setId(4);
		p.setName("Fortuner");
		p.setColor("Red");
		p.setBrand("Toyota");
		p.setPrice(5500000d);
		
		System.out.println(p.getId());
		System.out.println(p.getName());
		System.out.println(p.getColor());
		System.out.println(p.getBrand());
		System.out.println(p.getPrice());
		


}
}
