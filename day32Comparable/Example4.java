package day32Comparable;

public class Example4 implements Comparable<Example4>{
	
	private int id;
	private String name;
	private double price;
	

	public Example4(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Example3 [id=" + id + ", name=" + name + ", price=" + price + "]";
	}

	@Override
	public int compareTo(Example4 ex) {
		
		return this.name.compareTo(ex.name);

}
}